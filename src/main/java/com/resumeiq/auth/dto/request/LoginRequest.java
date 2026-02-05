package com.resumeiq.auth.dto.request;

public record LoginRequest(
    String email,
    String password
) {}
