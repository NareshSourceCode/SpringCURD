package com.optum.beans;

public class LoginResponse {
	public String message;
	public boolean isValidUser;

	public LoginResponse() {
		// TODO Auto-generated constructor stub
	}

	public LoginResponse(String message, boolean isValidUser) {
		super();
		this.message = message;
		this.isValidUser = isValidUser;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public boolean isValidUser() {
		return isValidUser;
	}

	public void setValidUser(boolean isValidUser) {
		this.isValidUser = isValidUser;
	}

	@Override
	public String toString() {
		return "LoginResponse [message=" + message + ", isValidUser=" + isValidUser + "]";
	}
}
