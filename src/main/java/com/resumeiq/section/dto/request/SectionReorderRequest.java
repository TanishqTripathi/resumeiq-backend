package com.resumeiq.section.dto.request;

import jakarta.validation.constraints.NotEmpty;

import java.util.List;
import java.util.UUID;

public record SectionReorderRequest(
    @NotEmpty(message = "Section order list cannot be empty")
    List<UUID> sectionIds
) {}

