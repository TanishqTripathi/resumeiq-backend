package com.resumeiq.auth.service;

import com.resumeiq.auth.dto.response.AuthResponse;
import com.resumeiq.auth.dto.request.LoginRequest;
import com.resumeiq.auth.dto.request.RegisterRequest;
import com.resumeiq.auth.jwt.JwtUtil;
import com.resumeiq.user.entity.User;
import com.resumeiq.user.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  private final JwtUtil jwtUtil;

  public AuthService(
      UserRepository userRepository,
      PasswordEncoder passwordEncoder,
      JwtUtil jwtUtil
  ) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
    this.jwtUtil = jwtUtil;
  }

  public AuthResponse register(RegisterRequest request) {

    userRepository.findByEmail(request.email())
        .ifPresent(user -> {
          throw new RuntimeException("Email already registered");
        });

    User user = User.builder()
        .email(request.email())
        .passwordHash(passwordEncoder.encode(request.password()))
        .fullName(request.fullName())
        .build();

    userRepository.save(user);

    String token = jwtUtil.generateToken(user.getId(), user.getEmail());

    return new AuthResponse(token);
  }

  public AuthResponse login(LoginRequest request) {

    User user = userRepository.findByEmail(request.email())
        .orElseThrow(() -> new RuntimeException("Invalid credentials"));

    if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
      throw new RuntimeException("Invalid credentials");
    }

    String token = jwtUtil.generateToken(user.getId(), user.getEmail());

    return new AuthResponse(token);
  }
}

