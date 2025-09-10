package com.wu.bugtracker.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;

import com.wu.bugtracker.ResponseDTO.CommentResponseDTO;
import com.wu.bugtracker.ResponseDTO.MessageResponseDTO;
import com.wu.bugtracker.entity.Comment;

public interface CommentService {
	MessageResponseDTO saveComment(Comment comment);
    CommentResponseDTO getCommentById(Long id);
    List<CommentResponseDTO> getCommentsByBug(Long bugId);
    List<CommentResponseDTO> getCommentsByUser(Long userId);
    ResponseEntity<MessageResponseDTO> updateComment(Long commentId, Comment updatedComment, String currentUserEmail);
	void deleteComment(Long commentId, String currentUserEmail);
}
