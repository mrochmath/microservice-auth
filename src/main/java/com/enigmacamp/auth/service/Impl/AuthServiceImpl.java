package com.enigmacamp.auth.service.Impl;

import com.enigmacamp.auth.dto.request.LoginRequest;
import com.enigmacamp.auth.dto.request.RegisterRequest;
import com.enigmacamp.auth.dto.response.LoginResponse;
import com.enigmacamp.auth.entity.Member;
import com.enigmacamp.auth.repository.AuthRepository;
import com.enigmacamp.auth.security.jwt.JwtUtil;
import com.enigmacamp.auth.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;



@Service
public class AuthServiceImpl implements AuthService {

AuthRepository authRepository;
	private final PasswordEncoder passwordEncoder;
	private final AuthenticationManager authenticationManager;
	private final JwtUtil jwtUtil;
	
	@Autowired
	public AuthServiceImpl(AuthRepository authRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
		this.authRepository = authRepository;
		this.passwordEncoder = passwordEncoder;
		this.authenticationManager = authenticationManager;
		this.jwtUtil = jwtUtil;
	}
	
	@Override
	public void register(RegisterRequest registerRequest) {
		
		if (authRepository.existsByUsername(registerRequest.getUsername())){
			throw new IllegalStateException("Username already exists");
		}
		
		Member member = new Member();
		member.setUsername(registerRequest.getUsername());
		member.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
		member.setEmail(registerRequest.getEmail());
		saveMember(member);
	}
	@Override
	public LoginResponse login(LoginRequest loginRequest) {
		Authentication authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(
						loginRequest.username(), loginRequest.password()
				)
		);
		String token = jwtUtil.generateToken(authentication);
		return new LoginResponse(token);
	}
	
	@Override
	public Member saveMember(Member member) {
		return authRepository.save(member);
	}

	@Override
	public boolean validateToken(String header) {
		if (header == null || !header.startsWith("Bearer ")){
			return false;
		}
		String token = header.substring(7);
		return jwtUtil.validateToken(token);
	}


}
