package com.resumeiq.common.exception;

import org.springframework.http.HttpStatus;

public class BadRequestException extends AppException {
  public BadRequestException(String message) {
    super("BAD_REQUEST", message, HttpStatus.NOT_FOUND);
  }
}
