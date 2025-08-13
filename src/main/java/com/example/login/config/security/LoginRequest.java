package com.example.login.config.security;

import lombok.Data;

@Data
public class LoginRequest {
	
	private String username;
	private String password;
	private String redirectUrl;

}
