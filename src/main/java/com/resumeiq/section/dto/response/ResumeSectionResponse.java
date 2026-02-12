package com.resumeiq.section.dto.response;

import java.util.UUID;

public record ResumeSectionResponse(
    UUID id,
    String type,
    String title,
    String content,
    Integer orderIndex,
    Boolean visible,
    Boolean custom
) {}


