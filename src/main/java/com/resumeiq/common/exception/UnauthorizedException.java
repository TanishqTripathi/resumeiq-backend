package com.resumeiq.common.exception;

import org.springframework.http.HttpStatus;

public class UnauthorizedException extends AppException {
  public UnauthorizedException() {
    super("UNAUTHORIZED", "Unauthorized access", HttpStatus.NOT_FOUND);
  }
}
