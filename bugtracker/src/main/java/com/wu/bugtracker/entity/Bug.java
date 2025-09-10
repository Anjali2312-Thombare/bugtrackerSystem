package com.wu.bugtracker.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.wu.bugtracker.utils.Priority;
import com.wu.bugtracker.utils.Severity;
import com.wu.bugtracker.utils.Status;

@Entity
@Table(name = "BUGS")
@JsonIgnoreProperties({"comments", "hibernateLazyInitializer", "handler"})

public class Bug {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "bug_seq")
    @SequenceGenerator(name = "bug_seq", sequenceName = "BUG_SEQ", allocationSize = 1)
    @Column(name = "BUG_ID")
    private Long id;

    @Column(name = "TITLE", length = 200, nullable = false)
    private String title;

    @Column(name = "DESCRIPTION", length = 1000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "PRIORITY", length = 20)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    @Column(name = "SEVERITY", length = 20)
    private Severity severity;

    @Enumerated(EnumType.STRING)
    @Column(name = "BUG_STATUS", length = 20)
    private Status status;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "REPORTED_BY")
    @JsonIgnoreProperties({"reportedBugs","assignedBugs","projects"})
    private User reportedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ASSIGNED_TO")
    @JsonIgnoreProperties({"reportedBugs","assignedBugs","projects"})
    private User assignedTo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PROJECT_ID")
    @JsonIgnoreProperties({"bugs", "hibernateLazyInitializer", "handler"})
    private Project project;


    @OneToMany(mappedBy = "bug", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("bug")
    private List<Comment> comments=new ArrayList<>() ;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }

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

	public User getReportedBy() {
		return reportedBy;
	}

	public void setReportedBy(User reportedBy) {
		this.reportedBy = reportedBy;
	}

	public User getAssignedTo() {
		return assignedTo;
	}

	public void setAssignedTo(User assignedTo) {
		this.assignedTo = assignedTo;
	}

	public Project getProject() {
		return project;
	}

	public void setProject(Project project) {
		this.project = project;
	}

	public List<Comment> getComments() {
		return comments;
	}

	public void setComments(List<Comment> comments) {
		this.comments = comments;
	}

	@Override
	public String toString() {
		return "Bug [id=" + id + ", title=" + title + ", description=" + description + ", priority=" + priority
				+ ", severity=" + severity + ", status=" + status + ", createdAt=" + createdAt + ", updatedAt="
				+ updatedAt + ", reportedBy=" + reportedBy + ", assignedTo=" + assignedTo + ", project=" + project
				+ ", comments=" + comments + "]";
	}

	public Bug() {
		
	}

    // getters, setters, constructors
    
}
