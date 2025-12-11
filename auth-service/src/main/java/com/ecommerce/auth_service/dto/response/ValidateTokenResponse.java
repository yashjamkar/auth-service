package com.ecommerce.auth_service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ValidateTokenResponse {
	private boolean valid;
	
	private Long userId;
	
	private String username;
	
	private String role;
}
