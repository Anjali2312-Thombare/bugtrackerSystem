package com.wu.bugtracker.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.wu.bugtracker.utils.Role;

@Entity
@Table(name = "USERS")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "projects", "reportedBugs", "assignedBugs"})
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_seq")
    @SequenceGenerator(name = "user_seq", sequenceName = "USER_SEQ", allocationSize = 1)
    @Column(name = "USER_ID")
    private Long id;

    @Column(name = "USERNAME", length = 100, nullable = false)
    private String username;

    @Column(name = "EMAIL", length = 150, nullable = false, unique = true)
    private String email;

    @Column(name = "PASSWORD", length = 200, nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "ROLE", length = 20)
    private Role role;
    
    @OneToMany(mappedBy = "reportedBy")
    private List<Bug> reportedBugs=new ArrayList<>();;

    @OneToMany(mappedBy = "assignedTo")
    private List<Bug> assignedBugs=new ArrayList<>();;

    @ManyToMany(mappedBy = "members")
    private List<Project> projects=new ArrayList<>();;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public List<Bug> getReportedBugs() {
		return reportedBugs;
	}

	public void setReportedBugs(List<Bug> reportedBugs) {
		this.reportedBugs = reportedBugs;
	}

	public List<Bug> getAssignedBugs() {
		return assignedBugs;
	}

	public void setAssignedBugs(List<Bug> assignedBugs) {
		this.assignedBugs = assignedBugs;
	}

	public List<Project> getProjects() {
		return projects;
	}

	public void setProjects(List<Project> projects) {
		this.projects = projects;
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", username=" + username + ", email=" + email + ", password=" + password + ", role="
				+ role + ", reportedBugs=" + reportedBugs + ", assignedBugs=" + assignedBugs + ", projects=" + projects
				+ "]";
	}

	public User() {
		super();
	}

    // getters, setters, constructors
    
}
