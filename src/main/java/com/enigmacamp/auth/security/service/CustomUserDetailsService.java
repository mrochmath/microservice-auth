package com.enigmacamp.auth.security.service;

import com.enigmacamp.auth.entity.Member;
import com.enigmacamp.auth.repository.AuthRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;


@Service
public class CustomUserDetailsService implements UserDetailsService {
	
	private final AuthRepository authRepository;
	
	@Autowired
	public CustomUserDetailsService(AuthRepository authRepository) {
		this.authRepository = authRepository;
	}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Member member = authRepository.findMemberByUsername(username);
//				.orElseThrow(() -> new UsernameNotFoundException("User not found "+username));

//		Set<GrantedAuthority> authorities = member.getRoles().stream()
//				.map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName()))
//				.collect(Collectors.toSet());
		
		return new User(member.getUsername(), member.getPassword(), Collections.emptyList());
	}
}
