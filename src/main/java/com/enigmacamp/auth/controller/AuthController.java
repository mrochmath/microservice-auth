package com.enigmacamp.auth.controller;

import com.enigmacamp.auth.dto.request.LoginRequest;
import com.enigmacamp.auth.dto.request.RegisterRequest;
import com.enigmacamp.auth.dto.response.LoginResponse;
import com.enigmacamp.auth.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	private final AuthService authService;
	
	@Autowired
	public AuthController(AuthService authService) {
		this.authService = authService;
	}
	
	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody RegisterRequest registerRequest){
		authService.register(registerRequest);
		return ResponseEntity.ok("Register Success!");
	}
	@PostMapping("/login")
	public LoginResponse login(@RequestBody LoginRequest loginRequest){
		return authService.login(loginRequest);
	}
	
}
