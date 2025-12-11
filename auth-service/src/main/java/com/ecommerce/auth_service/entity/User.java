package com.ecommerce.auth_service.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "user")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(unique=true, nullable=false, length=100)
	private String username;
	
	@Column(unique=true, nullable=false, length=100)
	private String email;
	
	@Column(nullable=false, length=255)
	@ToString.Exclude
	private String password;
	
	@Enumerated(EnumType.STRING)
	private Role role = Role.USER;
	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime createdAt;
	
}
