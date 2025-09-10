package com.wu.bugtracker.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wu.bugtracker.ResponseDTO.MessageResponseDTO;
import com.wu.bugtracker.ResponseDTO.ProjectInfoResponse;
import com.wu.bugtracker.entity.Project;
import com.wu.bugtracker.service.ProjectService;
import com.wu.bugtracker.utils.ApiPaths;

@RestController
@RequestMapping(ApiPaths.PROJECTS)
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping
    public ResponseEntity<MessageResponseDTO> createProject(@RequestBody Project project) {
        return ResponseEntity.ok(projectService.saveProject(project));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectInfoResponse> getProjectById(@PathVariable Long id) {
        return ResponseEntity.ok( projectService.getProjectById(id).orElse(null));
    }

    @GetMapping
    public ResponseEntity<List<ProjectInfoResponse>> getAllProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ProjectInfoResponse>> getProjectsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(projectService.getProjectsByUser(userId));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MessageResponseDTO> updateProject(@PathVariable Long id, @RequestBody Project projectDetails) {
        return ResponseEntity.ok(projectService.updateProject(id, projectDetails));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<MessageResponseDTO> deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }
}
