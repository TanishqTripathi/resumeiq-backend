package com.resumeiq.resume.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ResumeCreateRequest(
    @NotBlank(message = "Resume title is required")
    String title,

    @NotNull(message = "Template ID is required")
    UUID templateId
) {}
