package com.resumeiq.section.dto.request;

import jakarta.validation.constraints.NotNull;

import java.util.Map;

public record ResumeSectionUpdateRequest(
    @NotNull(message = "Resume title is required")
    String title,
    @NotNull(message = "Resume content is required")
    Map<String, Object> content,
    Boolean visible
) {}
