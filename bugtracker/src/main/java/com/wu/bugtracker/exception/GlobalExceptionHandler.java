package com.wu.bugtracker.exception;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.wu.bugtracker.ResponseDTO.MessageResponseDTO;

	@RestControllerAdvice
	public class GlobalExceptionHandler {

	    @ExceptionHandler(ApiException.class)
	    public ResponseEntity<MessageResponseDTO> handleApiException(ApiException ex) {
	        return ResponseEntity.status(ex.getStatus())
	                .body(new MessageResponseDTO(ex.getMessage(), (Long) null));
	    }

	    @ExceptionHandler(AccessDeniedException.class)
	    public ResponseEntity<MessageResponseDTO> handleAccessDenied(AccessDeniedException ex) {
	        return ResponseEntity.status(403)
	                .body(new MessageResponseDTO("Access Denied: " + ex.getMessage(), (Long) null));
	    }

	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<MessageResponseDTO> handleAll(Exception ex) {
	        return ResponseEntity.status(500)
	                .body(new MessageResponseDTO("Internal server error: " + ex.getMessage(), (Long) null));
	    }
	}
