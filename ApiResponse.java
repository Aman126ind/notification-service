package com.notification.demo.dto;

public class ApiResponse {

    private String status;
    private String message;
    private String error;
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	public ApiResponse(String status, String message, String error) {
		super();
		this.status = status;
		this.message = message;
		this.error = error;
	}

    // constructors, getters & setters
	
    
}

