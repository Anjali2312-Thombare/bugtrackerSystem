package com.wu.bugtracker.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.wu.bugtracker.ResponseDTO.MessageResponseDTO;
import com.wu.bugtracker.ResponseDTO.ProjectInfoResponse;
import com.wu.bugtracker.dao.ProjectRepository;
import com.wu.bugtracker.dao.UserRepository;
import com.wu.bugtracker.entity.Project;
import com.wu.bugtracker.entity.User;
import com.wu.bugtracker.exception.ResourceNotFoundException;

@Service
public class ProjectServiceImpl implements ProjectService {
    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    private String getCurrentUsername() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            return ((UserDetails) principal).getUsername();  // usually email or username
        } else {
            return principal.toString();
        }
    }

    @Override
    public MessageResponseDTO saveProject(Project project) {
        Project p = projectRepository.save(project);
        return new MessageResponseDTO("Project Created successfully!!", p.getId());
    }

    @Override
    public Optional<ProjectInfoResponse> getProjectById(Long id) {
        return projectRepository.findById(id)
            .map(project -> new ProjectInfoResponse(
                project.getId(),
                project.getName(),
                project.getDescription(),
                project.getMembers()
            ));
    }

    @Override
    public List<ProjectInfoResponse> getAllProjects() {
        List<Project> projects = projectRepository.findAll();

        return projects.stream()
            .map(project -> new ProjectInfoResponse(
                project.getId(),
                project.getName(),
                project.getDescription(),
                project.getMembers()
            ))
            .collect(Collectors.toList());
    }

    @Override
    public List<ProjectInfoResponse> getProjectsByUser(Long userId) {
        List<Project> projects = projectRepository.findByCreatedBy_Id(userId);

        return projects.stream()
            .map(project -> new ProjectInfoResponse(
                project.getId(),
                project.getName(),
                project.getDescription(),
                project.getMembers()
            ))
            .collect(Collectors.toList());
    }

    @Override
    public MessageResponseDTO deleteProject(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id " + id));

        String currentUsername = getCurrentUsername();
        if (!project.getCreatedBy().getEmail().equals(currentUsername)) {
            throw new AccessDeniedException("Forbidden: Only the creator can delete this project.");
        }

        projectRepository.delete(project);

        return new MessageResponseDTO("Project with id " + id + " deleted successfully", id);
    }

    @Override
    public MessageResponseDTO updateProject(Long id, Project projectDetails) {
        Project updatedProject = projectRepository.findById(id).map(project -> {

            String currentUsername = getCurrentUsername();
            if (!project.getCreatedBy().getEmail().equals(currentUsername)) {
                throw new AccessDeniedException("Forbidden: Only the creator can update this project.");
            }

            project.setName(projectDetails.getName());
            project.setDescription(projectDetails.getDescription());

            if (projectDetails.getMembers() != null && !projectDetails.getMembers().isEmpty()) {
                List<User> members = new ArrayList<>();
                for (User u : projectDetails.getMembers()) {
                    User member = userRepository.findById(u.getId())
                            .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + u.getId()));
                    members.add(member);
                }
                project.setMembers(members);
            }

            return projectRepository.save(project);
        }).orElseThrow(() -> new ResourceNotFoundException("Project not found with id " + id));

        return new MessageResponseDTO("Project updated successfully", updatedProject.getId());
    }
}
