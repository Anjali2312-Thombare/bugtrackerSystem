package com.wu.bugtracker.ResponseDTO;



import java.time.LocalDateTime;

import com.wu.bugtracker.utils.Priority;
import com.wu.bugtracker.utils.Severity;
import com.wu.bugtracker.utils.Status;

public class BugInforResponseDTO {

    private Long id;
    private String title;
    private String description;
    private Priority priority;
    private Severity severity;
    private Status status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private String reportedByEmail;
    private String assignedToEmail;
    private String projectName;

    public BugInforResponseDTO() {
    }

    public BugInforResponseDTO(Long id, String title, String description, Priority priority,
                              Severity severity, Status status, LocalDateTime createdAt,
                              LocalDateTime updatedAt, String reportedByEmail,
                              String assignedToEmail, String projectName) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.severity = severity;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.reportedByEmail = reportedByEmail;
        this.assignedToEmail = assignedToEmail;
        this.projectName = projectName;
    }

    // Getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public Severity getSeverity() {
        return severity;
    }

    public void setSeverity(Severity severity) {
        this.severity = severity;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getReportedByEmail() {
        return reportedByEmail;
    }

    public void setReportedByEmail(String reportedByEmail) {
        this.reportedByEmail = reportedByEmail;
    }

    public String getAssignedToEmail() {
        return assignedToEmail;
    }

    public void setAssignedToEmail(String assignedToEmail) {
        this.assignedToEmail = assignedToEmail;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }
}

