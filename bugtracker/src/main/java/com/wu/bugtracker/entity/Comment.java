package com.wu.bugtracker.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "COMMENTS")
//@JsonIgnoreProperties({"bug"})
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "comment_seq")
    @SequenceGenerator(name = "comment_seq", sequenceName = "COMMENT_SEQ", allocationSize = 1)
    @Column(name = "COMMENT_ID")
    private Long id;

    @Column(name = "MESSAGE", length = 500, nullable = false)
    private String message;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    @ManyToOne()
    @JoinColumn(name = "USER_ID")
    @JsonIgnoreProperties({"reportedBugs","assignedBugs","projects"})
    private User user;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "BUG_ID")
    private Bug bug;



    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Bug getBug() {
		return bug;
	}

	public void setBug(Bug bug) {
		this.bug = bug;
	}

	@Override
	public String toString() {
		return "Comment [id=" + id + ", message=" + message + ", createdAt=" + createdAt + ", user=" + user + ", bug="
				+ bug + "]";
	}

	public Comment() {
		
	}
    
    

    // getters, setters, constructors
}
