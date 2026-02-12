package com.resumeiq.auth.dto.request;

import jakarta.validation.constraints.*;

public record RegisterRequest(
    @NotNull @Email
    String email,
    @NotNull @Size (min = 8)
    String password,
    @NotBlank(message = "Full name is required")
    @Size(min = 3, max = 16, message = "Full name must be between 3 and 50 characters")
    @Pattern(
        regexp = "^[A-Za-z]+(\\s[A-Za-z]+)+$",
        message = "Enter a valid full name (first & last name)"
    )
    String fullName
) {}
