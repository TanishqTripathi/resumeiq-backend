package com.resumeiq.auth.dto.request;

public record RegisterRequest(
    String email,
    String password,
    String fullName
) {}
