package com.wu.bugtracker.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import com.wu.bugtracker.ResponseDTO.BugInforResponseDTO;
import com.wu.bugtracker.ResponseDTO.MessageResponseDTO;
import com.wu.bugtracker.dao.BugRepository;
import com.wu.bugtracker.entity.Bug;
import com.wu.bugtracker.exception.ResourceNotFoundException;
import com.wu.bugtracker.utils.Status;

@Service
public class BugServiceImpl implements BugService {
    private final BugRepository bugRepository;

    public BugServiceImpl(BugRepository bugRepository) {
        this.bugRepository = bugRepository;
    }

    @Override
    public MessageResponseDTO saveBug(Bug bug) {
        Bug b = bugRepository.save(bug);
        return new MessageResponseDTO("Bug is reported successfully!!", b.getId());
    }

    @Override
    public Optional<BugInforResponseDTO> getBugById(Long id) {
        return bugRepository.findById(id)
            .map(bug -> new BugInforResponseDTO(
                bug.getId(),
                bug.getTitle(),
                bug.getDescription(),
                bug.getPriority(),
                bug.getSeverity(),
                bug.getStatus(),
                bug.getCreatedAt(),
                bug.getUpdatedAt(),
                bug.getReportedBy() != null ? bug.getReportedBy().getEmail() : null,
                bug.getAssignedTo() != null ? bug.getAssignedTo().getEmail() : null,
                bug.getProject() != null ? bug.getProject().getName() : null
            ));
    }

    @Override
    public List<BugInforResponseDTO> getAllBugs() {
        List<Bug> bugs = bugRepository.findAll();

        return bugs.stream()
            .map(bug -> new BugInforResponseDTO(
                bug.getId(),
                bug.getTitle(),
                bug.getDescription(),
                bug.getPriority(),
                bug.getSeverity(),
                bug.getStatus(),
                bug.getCreatedAt(),
                bug.getUpdatedAt(),
                bug.getReportedBy() != null ? bug.getReportedBy().getEmail() : null,
                bug.getAssignedTo() != null ? bug.getAssignedTo().getEmail() : null,
                bug.getProject() != null ? bug.getProject().getName() : null
            ))
            .collect(Collectors.toList());
    }

    @Override
    public List<BugInforResponseDTO> getBugsByProject(Long projectId) {
        List<Bug> bugs = bugRepository.findByProject_Id(projectId);

        return bugs.stream()
            .map(bug -> new BugInforResponseDTO(
                bug.getId(),
                bug.getTitle(),
                bug.getDescription(),
                bug.getPriority(),
                bug.getSeverity(),
                bug.getStatus(),
                bug.getCreatedAt(),
                bug.getUpdatedAt(),
                bug.getReportedBy() != null ? bug.getReportedBy().getEmail() : null,
                bug.getAssignedTo() != null ? bug.getAssignedTo().getEmail() : null,
                bug.getProject() != null ? bug.getProject().getName() : null
            ))
            .collect(Collectors.toList());
    }

    @Override
    public List<BugInforResponseDTO> getBugsByAssignee(Long userId) {
        List<Bug> bugs = bugRepository.findByAssignedTo_Id(userId);

        return bugs.stream()
            .map(bug -> new BugInforResponseDTO(
                bug.getId(),
                bug.getTitle(),
                bug.getDescription(),
                bug.getPriority(),
                bug.getSeverity(),
                bug.getStatus(),
                bug.getCreatedAt(),
                bug.getUpdatedAt(),
                bug.getReportedBy() != null ? bug.getReportedBy().getEmail() : null,
                bug.getAssignedTo() != null ? bug.getAssignedTo().getEmail() : null,
                bug.getProject() != null ? bug.getProject().getName() : null
            ))
            .collect(Collectors.toList());
    }

    @Override
    public List<BugInforResponseDTO> getBugsByReporter(Long userId) {
        List<Bug> bugs = bugRepository.findByReportedBy_Id(userId);

        return bugs.stream()
            .map(bug -> new BugInforResponseDTO(
                bug.getId(),
                bug.getTitle(),
                bug.getDescription(),
                bug.getPriority(),
                bug.getSeverity(),
                bug.getStatus(),
                bug.getCreatedAt(),
                bug.getUpdatedAt(),
                bug.getReportedBy() != null ? bug.getReportedBy().getEmail() : null,
                bug.getAssignedTo() != null ? bug.getAssignedTo().getEmail() : null,
                bug.getProject() != null ? bug.getProject().getName() : null
            ))
            .collect(Collectors.toList());
    }

    @Override
    public List<BugInforResponseDTO> getBugsByStatus(Status status) {
        List<Bug> bugs = bugRepository.findByStatus(status);

        return bugs.stream()
            .map(bug -> new BugInforResponseDTO(
                bug.getId(),
                bug.getTitle(),
                bug.getDescription(),
                bug.getPriority(),
                bug.getSeverity(),
                bug.getStatus(),
                bug.getCreatedAt(),
                bug.getUpdatedAt(),
                bug.getReportedBy() != null ? bug.getReportedBy().getEmail() : null,
                bug.getAssignedTo() != null ? bug.getAssignedTo().getEmail() : null,
                bug.getProject() != null ? bug.getProject().getName() : null
            ))
            .collect(Collectors.toList());
    }

    @Override
    public MessageResponseDTO updateBug(Long id, Bug updatedBug, String currentUserEmail) {
        Bug bug = bugRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Bug not found with id " + id));

        // Only the reporter can update
        if (!bug.getReportedBy().getEmail().equals(currentUserEmail)) {
            throw new AccessDeniedException("You are not allowed to update this bug");
        }

        bug.setTitle(updatedBug.getTitle());
        bug.setDescription(updatedBug.getDescription());
        bug.setPriority(updatedBug.getPriority());
        bug.setSeverity(updatedBug.getSeverity());
        bug.setStatus(updatedBug.getStatus());

        Bug savedBug = bugRepository.save(bug);

        return new MessageResponseDTO("Bug updated successfully", savedBug.getId());
    }

    @Override
    public MessageResponseDTO deleteBug(Long id, String currentUserEmail) {
        Bug bug = bugRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Bug not found with id " + id));

        // Only the reporter can delete
        if (!bug.getReportedBy().getEmail().equals(currentUserEmail)) {
            throw new AccessDeniedException("You are not allowed to delete this bug");
        }

        bugRepository.delete(bug);

        return new MessageResponseDTO("Bug with id " + id + " deleted successfully", id);
    }
}
