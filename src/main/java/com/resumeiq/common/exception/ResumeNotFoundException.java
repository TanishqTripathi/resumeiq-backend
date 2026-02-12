package com.resumeiq.common.exception;

import org.springframework.http.HttpStatus;

public class ResumeNotFoundException extends AppException {
  public ResumeNotFoundException() {
    super("RESUME_NOT_FOUND", "Resume not found", HttpStatus.NOT_FOUND);
  }
}
