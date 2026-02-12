package com.resumeiq.template.dto.response;

import java.util.UUID;

public record ResumeTemplateResponse(
    UUID id,
    String name,
    String category
) {}
