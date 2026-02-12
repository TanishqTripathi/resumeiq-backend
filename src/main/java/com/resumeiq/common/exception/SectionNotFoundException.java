package com.resumeiq.common.exception;

import org.springframework.http.HttpStatus;

public class SectionNotFoundException extends AppException {
  public SectionNotFoundException() {
    super("SECTION NOT FOUND", "Section Not Found", HttpStatus.NOT_FOUND);
  }
}
