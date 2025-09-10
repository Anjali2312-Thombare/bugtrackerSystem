package com.wu.bugtracker.service;

import java.util.List;
import java.util.Optional;

import com.wu.bugtracker.ResponseDTO.MessageResponseDTO;
import com.wu.bugtracker.ResponseDTO.ProjectInfoResponse;
import com.wu.bugtracker.entity.Project;

public interface ProjectService {
	MessageResponseDTO saveProject(Project project);
    Optional<ProjectInfoResponse> getProjectById(Long id);
    List<ProjectInfoResponse> getAllProjects();
    List<ProjectInfoResponse> getProjectsByUser(Long userId);
    MessageResponseDTO deleteProject(Long id);
    MessageResponseDTO updateProject(Long id, Project projectDetails);
}

