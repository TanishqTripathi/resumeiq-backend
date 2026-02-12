package com.resumeiq.template.controller;

import com.resumeiq.common.dto.response.SuccessResponse;
import com.resumeiq.template.dto.response.ResumeTemplateResponse;
import com.resumeiq.template.service.ResumeTemplateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/templates")
public class ResumeTemplateController {

  private final ResumeTemplateService templateService;

  public ResumeTemplateController(ResumeTemplateService templateService) {
    this.templateService = templateService;
  }

  @GetMapping
  public ResponseEntity<SuccessResponse<List<ResumeTemplateResponse>>> getTemplates() {
    return ResponseEntity.ok(SuccessResponse.of(templateService.getActiveTemplates()));
  }

  @GetMapping("/{templateId}")
  public ResponseEntity<SuccessResponse<Map<String, Object>>> getTemplateConfig(
      @PathVariable UUID templateId
  ) {
    return ResponseEntity.ok(SuccessResponse.of(templateService.getTemplateConfig(templateId)));
  }
}
