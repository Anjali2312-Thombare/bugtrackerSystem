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

import com.wu.bugtracker.ResponseDTO.CommentResponseDTO;
import com.wu.bugtracker.ResponseDTO.MessageResponseDTO;
import com.wu.bugtracker.entity.Comment;
import com.wu.bugtracker.service.CommentService;
import com.wu.bugtracker.utils.ApiPaths;

@RestController
@RequestMapping(ApiPaths.COMMENTS)
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping
    public ResponseEntity<MessageResponseDTO> createComment(@RequestBody Comment comment) {
        return ResponseEntity.ok(commentService.saveComment(comment));
    }

    @GetMapping("/{id}")
    public CommentResponseDTO getCommentById(@PathVariable Long id) {
        return commentService.getCommentById(id);
    }

    @GetMapping("/bug/{bugId}")
    public ResponseEntity<List<CommentResponseDTO>> getCommentsByBug(@PathVariable Long bugId) {
        return ResponseEntity.ok(commentService.getCommentsByBug(bugId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<CommentResponseDTO>> getCommentsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(commentService.getCommentsByUser(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MessageResponseDTO> updateComment(
            @PathVariable Long id,
            @RequestBody Comment comment,
            Authentication authentication) {
        
        String currentUserEmail = authentication.getName();
        
        return commentService.updateComment(id, comment, currentUserEmail);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteComment(
            @PathVariable Long id,
            Authentication authentication) {
        
        String currentUserEmail = authentication.getName();
        commentService.deleteComment(id, currentUserEmail);
        return ResponseEntity.ok("Comment deleted successfully");
    }
}
