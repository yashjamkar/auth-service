package com.ecommerce.auth_service.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.auth_service.config.JwtUtil;
import com.ecommerce.auth_service.dto.request.LoginRequest;
import com.ecommerce.auth_service.dto.request.RegisterRequest;
import com.ecommerce.auth_service.dto.request.ValidateTokenRequest;
import com.ecommerce.auth_service.dto.response.LoginResponse;
import com.ecommerce.auth_service.dto.response.ValidateTokenResponse;
import com.ecommerce.auth_service.entity.Role;
import com.ecommerce.auth_service.entity.User;
import com.ecommerce.auth_service.repository.UserRepository;

@Service
public class AuthService {
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	public User register(RegisterRequest request) {
		
		if(userRepository.existsByUsername(request.getUsername())) {
			throw new RuntimeException("Username already exists");
		}
		
		if(userRepository.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Email already exists");
		}
		
		User user = new User();
		
		user.setUsername(request.getUsername());
		user.setEmail(request.getEmail());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		
		user.setRole(Role.USER);
		
		return userRepository.save(user);
	}
	
	public LoginResponse login(LoginRequest request) {
		Optional<User> userOptional = userRepository.findByUsername(request.getUsername());
		if(!userOptional.isEmpty()) {
			User user = userOptional.get();
			if(passwordEncoder.matches(request.getPassword(), user.getPassword())) {
				String token = jwtUtil.generateToken(user.getUsername(), user.getId(), user.getRole().toString());
				
				return new LoginResponse(token, user.getUsername(),user.getRole().toString());
			} else {
				throw new RuntimeException("Invalid Credentials");
			}
		} else {
			throw new RuntimeException("Invalid Credentials");
		}
	}
	
	public ValidateTokenResponse validateToken(ValidateTokenRequest request) {
		
		String token = request.getToken();
		
		ValidateTokenResponse response = new ValidateTokenResponse();
		
		if(jwtUtil.validateToken(token)) {
			response.setUserId(jwtUtil.extractUserId(token));
			response.setRole(jwtUtil.extractRole(token));
			response.setUsername(jwtUtil.extractUsername(token));
			response.setValid(true);
		} else {
			response.setValid(false);	
		}
		
		return response;
	}
}
