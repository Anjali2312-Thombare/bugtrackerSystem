package com.wu.bugtracker.ResponseDTO;



import java.time.LocalDateTime;

public class CommentResponseDTO {

    private Long id;
    private String message;
    private LocalDateTime createdAt;
    private String userEmail;
    private Long bugId;

    public CommentResponseDTO() {
    }

    public CommentResponseDTO(Long id, String message, LocalDateTime createdAt, String userEmail, Long bugId) {
        this.id = id;
        this.message = message;
        this.createdAt = createdAt;
        this.userEmail = userEmail;
        this.bugId = bugId;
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

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public Long getBugId() {
        return bugId;
    }

    public void setBugId(Long bugId) {
        this.bugId = bugId;
    }

    @Override
    public String toString() {
        return "CommentResponseDTO{" +
                "id=" + id +
                ", message='" + message + '\'' +
                ", createdAt=" + createdAt +
                ", userEmail='" + userEmail + '\'' +
                ", bugId=" + bugId +
                '}';
    }
}

