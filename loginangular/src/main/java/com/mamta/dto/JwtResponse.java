package com.mamta.dto;

public class JwtResponse {

	private String token;
	private String message;
	private String username;
	public JwtResponse(String token, String message,String username) {
		super();
		this.token = token;
		this.message = message;
		this.username=username;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	
	
}
