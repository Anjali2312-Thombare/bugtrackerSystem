package com.wu.bugtracker.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import com.wu.bugtracker.ResponseDTO.CommentResponseDTO;
import com.wu.bugtracker.ResponseDTO.MessageResponseDTO;
import com.wu.bugtracker.dao.CommentRepository;
import com.wu.bugtracker.entity.Comment;
import com.wu.bugtracker.exception.ResourceNotFoundException;

@Service
public class CommentServiceImpl implements CommentService {
    private final CommentRepository commentRepository;

    public CommentServiceImpl(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    @Override
    public MessageResponseDTO saveComment(Comment comment) {
        Comment c = commentRepository.save(comment);
        return new MessageResponseDTO("Comment added successfully!!", c.getId());
    }

    @Override
    public CommentResponseDTO getCommentById(Long id) {
        Comment comment = commentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Comment not found with id: " + id));

        return new CommentResponseDTO(
            comment.getId(),
            comment.getMessage(),
            comment.getCreatedAt(),
            comment.getUser() != null ? comment.getUser().getEmail() : null,
            comment.getBug() != null ? comment.getBug().getId() : null
        );
    }

    @Override
    public List<CommentResponseDTO> getCommentsByBug(Long bugId) {
        List<Comment> comments = commentRepository.findByBug_Id(bugId);

        return comments.stream()
            .map(comment -> new CommentResponseDTO(
                comment.getId(),
                comment.getMessage(),
                comment.getCreatedAt(),
                comment.getUser() != null ? comment.getUser().getEmail() : null,
                comment.getBug() != null ? comment.getBug().getId() : null
            ))
            .collect(Collectors.toList());
    }

    @Override
    public List<CommentResponseDTO> getCommentsByUser(Long userId) {
        List<Comment> comments = commentRepository.findByUser_Id(userId);

        return comments.stream()
            .map(comment -> new CommentResponseDTO(
                comment.getId(),
                comment.getMessage(),
                comment.getCreatedAt(),
                comment.getUser() != null ? comment.getUser().getEmail() : null,
                comment.getBug() != null ? comment.getBug().getId() : null
            ))
            .collect(Collectors.toList());
    }

    @Override
    public ResponseEntity<MessageResponseDTO> updateComment(Long commentId, Comment updatedComment, String currentUserEmail) {
        Comment existingComment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found with id: " + commentId));

        // Check if current user is the creator
        if (!existingComment.getUser().getEmail().equals(currentUserEmail)) {
            throw new AccessDeniedException("You are not authorized to update this comment");
        }

        // Update the message
        existingComment.setMessage(updatedComment.getMessage());

        // Save updated comment
        Comment savedComment = commentRepository.save(existingComment);

        // Return proper response
        MessageResponseDTO response = new MessageResponseDTO("Comment updated successfully", savedComment.getId());
        return ResponseEntity.ok(response);
    }

    @Override
    public void deleteComment(Long commentId, String currentUserEmail) {
        Comment existingComment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found with id: " + commentId));

        // Check if current user is the creator
        if (!existingComment.getUser().getEmail().equals(currentUserEmail)) {
            throw new AccessDeniedException("You are not authorized to delete this comment");
        }

        commentRepository.delete(existingComment);
    }
}
