package com.resumeiq.auth.service;

import com.resumeiq.auth.dto.response.AuthResponse;
import com.resumeiq.auth.dto.request.LoginRequest;
import com.resumeiq.auth.dto.request.RegisterRequest;
import com.resumeiq.auth.jwt.JwtUtil;
import com.resumeiq.common.exception.UnauthorizedException;
import com.resumeiq.user.entity.User;
import com.resumeiq.user.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

  @Transactional
  public AuthResponse register(RegisterRequest request) {

    userRepository.findByEmail(request.email())
        .ifPresent(user -> {
          throw new UnauthorizedException();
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
        .orElseThrow(UnauthorizedException::new);

    if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
      throw new UnauthorizedException();
    }

    String token = jwtUtil.generateToken(user.getId(), user.getEmail());

    return new AuthResponse(token);
  }
}

