package com.wu.bugtracker.ResponseDTO;

public class MessageResponseDTO {
	
	private String message;
	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	private long id;
	
	public MessageResponseDTO(String message, long id) {
		this.message=message;
		this.id=id;
	}

	

	@Override
	public String toString() {
		return "MessageResponseDTO [message=" + message + ", id=" + id + "]";
	}

}
