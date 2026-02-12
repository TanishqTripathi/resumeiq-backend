package com.resumeiq.auth.jwt;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.UUID;

@Component
public class JwtUtil {

  private final Key key;
  private final long expiration;

  public JwtUtil(
      @Value("${jwt.secret}") String secret,
      @Value("${jwt.expiration}") long expiration
  ) {
    this.key = Keys.hmacShaKeyFor(secret.getBytes());
    this.expiration = expiration;
  }

  public String generateToken(UUID userId, String email) {
    return Jwts.builder()
        .setSubject(userId.toString())
        .claim("email", email)
        .setIssuedAt(new Date())
        .setExpiration(new Date(System.currentTimeMillis() + expiration))
        .signWith(key, SignatureAlgorithm.HS256)
        .compact();
  }

  public Claims validateToken(String token) {
    try {
      return Jwts.parserBuilder()
          .setSigningKey(key)
          .setAllowedClockSkewSeconds(30)
          .build()
          .parseClaimsJws(token)
          .getBody();
    } catch (ExpiredJwtException e) {
      throw new JwtException("JWT token expired", e);
    } catch (JwtException e) {
      throw new JwtException("Invalid JWT token", e);
    }
  }
}
