package com.resumeiq.resume.controller;

import com.resumeiq.auth.security.UserPrincipal;
import com.resumeiq.common.dto.response.SuccessResponse;
import com.resumeiq.resume.dto.request.ResumeCreateRequest;
import com.resumeiq.resume.dto.response.ResumeResponse;
import com.resumeiq.resume.service.ResumeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/resumes")
public class ResumeController {

  private final ResumeService resumeService;

  public ResumeController(ResumeService resumeService) {
    this.resumeService = resumeService;
  }

  @PostMapping
  public ResponseEntity<SuccessResponse<Map<String, UUID>>> createResume(
      @Valid @RequestBody ResumeCreateRequest request,
      @AuthenticationPrincipal UserPrincipal principal
  ) {
    UUID userId = UUID.fromString(principal.getUserId().toString());
    UUID resumeId = resumeService.createResume(userId, request);

    return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(SuccessResponse.of(Map.of("resumeId", resumeId)));
  }

  @GetMapping
  public ResponseEntity<SuccessResponse<List<ResumeResponse>>> getUserResumes(@AuthenticationPrincipal UserPrincipal principal) {
    UUID userId = UUID.fromString(principal.getUserId().toString());
    return ResponseEntity.ok(SuccessResponse.of(resumeService.getUserResumes(userId)));
  }

  @DeleteMapping("/{resumeId}")
  public ResponseEntity<SuccessResponse<Map<String, Object>>> deleteResume(
      @PathVariable UUID resumeId,
      @AuthenticationPrincipal UserPrincipal principal
  ) {
    ResumeResponse deleted = resumeService.deleteResume(resumeId, principal.getUserId());

    return ResponseEntity.ok(SuccessResponse.of(Map.of(
        "id", deleted.id(),
        "title", deleted.title(),
        "templateName", deleted.templateName(),
        "message", "Resume deleted successfully"
    )));
  }

  @GetMapping("/{resumeId}/pdf")
  public ResponseEntity<byte[]> downloadResumePdf(
      @PathVariable UUID resumeId,
      @AuthenticationPrincipal UserPrincipal principal
  ) {
    byte[] pdf = resumeService.generateResumePdf(
        resumeId,
        principal.getUserId()
    );

    return ResponseEntity.ok()
        .header(
            "Content-Disposition",
            "attachment; filename=resume.pdf"
        )
        .contentType(org.springframework.http.MediaType.APPLICATION_PDF)
        .body(pdf);
  }

}
