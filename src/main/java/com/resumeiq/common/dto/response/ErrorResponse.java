package com.resumeiq.common.dto.response;

import java.time.Instant;

public record ErrorResponse(
    boolean success,
    ErrorDetail error,
    Instant timestamp
) {
  public record ErrorDetail(String code, String message) {}
}
