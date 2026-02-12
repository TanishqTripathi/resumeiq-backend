package com.resumeiq.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;

import java.util.Optional;
import java.util.UUID;

@Configuration
public class AuditorAwareConfig {

  @Bean
  public AuditorAware<UUID> auditorProvider() {
    return Optional::empty; // later: SecurityContext user id
  }
}
