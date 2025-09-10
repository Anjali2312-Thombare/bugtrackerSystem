package com.wu.bugtracker.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wu.bugtracker.ResponseDTO.BugInforResponseDTO;
import com.wu.bugtracker.ResponseDTO.MessageResponseDTO;
import com.wu.bugtracker.entity.Bug;
import com.wu.bugtracker.service.BugService;
import com.wu.bugtracker.utils.ApiPaths;
import com.wu.bugtracker.utils.Status;


@RestController
@RequestMapping(ApiPaths.BUGS)
public class BugController {

    private final BugService bugService;

    public BugController(BugService bugService) {
        this.bugService = bugService;
    }

    @PostMapping
    public ResponseEntity<MessageResponseDTO > createBug(@RequestBody Bug bug) {
        return ResponseEntity.ok(bugService.saveBug(bug));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BugInforResponseDTO > getBugById(@PathVariable Long id) {
        return ResponseEntity.ok(bugService.getBugById(id).orElse(null));
    }

    @GetMapping
    public ResponseEntity< List<BugInforResponseDTO>> getAllBugs() {
        return ResponseEntity.ok(bugService.getAllBugs());
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity< List<BugInforResponseDTO>>  getBugsByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(bugService.getBugsByProject(projectId));
    }

    @GetMapping("/assignee/{userId}")
    public ResponseEntity< List<BugInforResponseDTO>> getBugsByAssignee(@PathVariable Long userId) {
        return ResponseEntity.ok(bugService.getBugsByAssignee(userId));
    }

    @GetMapping("/reporter/{userId}")
    public ResponseEntity< List<BugInforResponseDTO>> getBugsByReporter(@PathVariable Long userId) {
        return ResponseEntity.ok(bugService.getBugsByReporter(userId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity< List<BugInforResponseDTO>> getBugsByStatus(@PathVariable Status status) {
        return ResponseEntity.ok(bugService.getBugsByStatus(status));
    }
    @PutMapping("/{id}")
    public ResponseEntity<MessageResponseDTO> updateBug(@PathVariable Long id, @RequestBody Bug bug, Authentication authentication) {
        String currentUserEmail = authentication.getName();
        return ResponseEntity.ok(bugService.updateBug(id, bug, currentUserEmail));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MessageResponseDTO> deleteBug(@PathVariable Long id, Authentication authentication) {
        String currentUserEmail = authentication.getName();
        bugService.deleteBug(id, currentUserEmail);
        return ResponseEntity.noContent().build();
    }
}
