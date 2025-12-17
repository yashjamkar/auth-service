package com.ecommerce.auth_service.config;

import java.nio.charset.StandardCharsets;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

  @Value("${jwt.secret}")
  private String secret;

  @Value("${jwt.expiration}")
  private Long expiration;

  private SecretKey getSigningKey() {
    byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
    return Keys.hmacShaKeyFor(keyBytes);
  }

  public String generateToken(String username, Long userId, String role) {
    return Jwts.builder()
      .subject(username)
      .claim("userId", userId)
      .claim("role", role)
      .issuedAt(new Date(System.currentTimeMillis()))
      .expiration(new Date(System.currentTimeMillis() + expiration))
      .signWith(getSigningKey())
      .compact();
  }

  private Claims extractAllClaims(String token) {
    return Jwts.parser()
      .verifyWith(getSigningKey())
      .build()
      .parseSignedClaims(token)
      .getPayload();
  }

  public String extractUsername(String token) {
    Claims claim = extractAllClaims(token);

    return (claim.getSubject());
  }

  public Long extractUserId(String token) {
    Claims claim = extractAllClaims(token);

    return (claim.get("userId", Long.class));

  }

  public String extractRole(String token) {
    Claims claim = extractAllClaims(token);

    return (claim.get("role", String.class));
  }

  public boolean validateToken(String token) {
    try {
      Jwts.parser()
        .verifyWith(getSigningKey())
        .build()
        .parseSignedClaims(token);

      return true;
    } catch (JwtException err) {
      return false;
    }
  }
}