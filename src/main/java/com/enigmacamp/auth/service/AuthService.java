package com.enigmacamp.auth.service;

import com.enigmacamp.auth.dto.request.LoginRequest;
import com.enigmacamp.auth.dto.request.RegisterRequest;
import com.enigmacamp.auth.dto.response.LoginResponse;
import com.enigmacamp.auth.entity.Member;

public interface AuthService {
	void register(RegisterRequest registerRequest);
	LoginResponse login(LoginRequest loginRequest);
	Member saveMember(Member member);
	boolean validateToken(String header);
}

