package com.resumeiq.common.exception;

import com.resumeiq.common.dto.response.ErrorResponse;
import com.resumeiq.common.dto.response.ErrorResponse.ErrorDetail;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(AppException.class)
  public ResponseEntity<ErrorResponse> handleAppException(AppException ex) {
    return ResponseEntity.status(ex.getStatus()).body(
        new ErrorResponse(false, new ErrorDetail(ex.getErrorCode(), ex.getMessage()), Instant.now())
    );
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex) {
    String message = ex.getBindingResult()
        .getFieldErrors()
        .stream()
        .findFirst()
        .map(error -> error.getField() + ": " + error.getDefaultMessage())
        .orElse("Validation error");

    return ResponseEntity.badRequest().body(
        new ErrorResponse(false, new ErrorDetail("VALIDATION_ERROR", message), Instant.now())
    );
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> handleGeneric(Exception ex) {
    ex.printStackTrace();
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
        new ErrorResponse(false, new ErrorDetail("INTERNAL_ERROR", "Something went wrong"), Instant.now())
    );
  }
}
