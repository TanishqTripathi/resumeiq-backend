package com.resumeiq.common.exception;

import org.springframework.http.HttpStatus;

public class TemplateNotFoundException extends AppException {
  public TemplateNotFoundException() {
    super("TEMPLATE_NOT_FOUND", "Template not found", HttpStatus.NOT_FOUND);
  }
}
