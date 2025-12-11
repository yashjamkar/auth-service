package com.ecommerce.auth_service.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
	@NotBlank
	@Size(min=3, max=50, message="username should be minimum 3 and maximum 50 charecters")
	private String username;
	
	@NotBlank
	@Email
	@Size(max=100)
	private String email;
	
	@NotBlank
	@Size(min=6, message="Password should be minimum 6 charecters")
	private String password;
	
}
