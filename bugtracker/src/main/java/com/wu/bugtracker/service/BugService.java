package com.wu.bugtracker.service;

import java.util.List;
import java.util.Optional;

import com.wu.bugtracker.ResponseDTO.BugInforResponseDTO;
import com.wu.bugtracker.ResponseDTO.MessageResponseDTO;
import com.wu.bugtracker.entity.Bug;
import com.wu.bugtracker.utils.Status;

public interface BugService {
	MessageResponseDTO saveBug(Bug bug);
    Optional<BugInforResponseDTO> getBugById(Long id);
    List<BugInforResponseDTO> getAllBugs();
    List<BugInforResponseDTO> getBugsByProject(Long projectId);
    List<BugInforResponseDTO> getBugsByAssignee(Long userId);
    List<BugInforResponseDTO> getBugsByReporter(Long userId);
    List<BugInforResponseDTO> getBugsByStatus(Status status);
    MessageResponseDTO deleteBug(Long id, String currentUserEmail);
    MessageResponseDTO updateBug(Long id, Bug updatedBug, String currentUserEmail);
}
