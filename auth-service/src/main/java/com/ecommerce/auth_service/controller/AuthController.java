package com.ecommerce.auth_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ecommerce.auth_service.dto.request.LoginRequest;
import com.ecommerce.auth_service.dto.request.RegisterRequest;
import com.ecommerce.auth_service.dto.request.ValidateTokenRequest;
import com.ecommerce.auth_service.dto.response.LoginResponse;
import com.ecommerce.auth_service.dto.response.ValidateTokenResponse;
import com.ecommerce.auth_service.entity.User;
import com.ecommerce.auth_service.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
	private AuthService authService;
	
	@PostMapping("/register")
	public ResponseEntity<User> register(@Valid @RequestBody RegisterRequest request){
		User user = authService.register(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(user);
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request){
		LoginResponse loginResponse = authService.login(request);
		return ResponseEntity.ok(loginResponse);
	}
	
	@PostMapping("/validate")
	public ResponseEntity<ValidateTokenResponse> validateToken(@RequestHeader("Authorization") String authHeader){
		String token = authHeader.substring(7);
		
		ValidateTokenRequest validateTokenRequest = new ValidateTokenRequest();
		
		validateTokenRequest.setToken(token);
		
		ValidateTokenResponse validateTokenResponse = authService.validateToken(validateTokenRequest);
		
		if(validateTokenResponse.isValid()) {
			return ResponseEntity.ok(validateTokenResponse);
		} else { 
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(validateTokenResponse);
		}
	}
	
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<String> handleRuntimeException(RuntimeException ex){
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
	}
}
