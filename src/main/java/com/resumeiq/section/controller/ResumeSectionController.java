package com.resumeiq.section.controller;

import com.resumeiq.auth.security.UserPrincipal;
import com.resumeiq.common.dto.response.SuccessResponse;
import com.resumeiq.section.dto.request.ResumeSectionCreateRequest;
import com.resumeiq.section.dto.request.ResumeSectionUpdateRequest;
import com.resumeiq.section.dto.request.SectionReorderRequest;
import com.resumeiq.section.dto.response.ResumeSectionResponse;
import com.resumeiq.section.service.ResumeSectionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class ResumeSectionController {

  private final ResumeSectionService sectionService;

  public ResumeSectionController(ResumeSectionService sectionService) {
    this.sectionService = sectionService;
  }

  @PostMapping("/resumes/{resumeId}/sections")
  public ResponseEntity<SuccessResponse<Map<String, UUID>>> addSection(
      @PathVariable UUID resumeId,
      @Valid @RequestBody ResumeSectionCreateRequest request,
      @AuthenticationPrincipal UserPrincipal principal
  ) {
    UUID sectionId = sectionService.addSection(resumeId, principal.getUserId(), request);

    return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(SuccessResponse.of(Map.of("sectionId", sectionId)));
  }

  @GetMapping("/resumes/{resumeId}/sections")
  public ResponseEntity<SuccessResponse<List<ResumeSectionResponse>>> getSections(
      @PathVariable UUID resumeId,
      @AuthenticationPrincipal UserPrincipal principal
  ) {
    return ResponseEntity.ok(SuccessResponse.of(sectionService.getSections(resumeId, principal.getUserId())));
  }

  @PutMapping("/sections/{sectionId}")
  public ResponseEntity<SuccessResponse<String>> updateSection(
      @PathVariable UUID sectionId,
      @Valid @RequestBody ResumeSectionUpdateRequest request,
      @AuthenticationPrincipal UserPrincipal principal
  ) {
    sectionService.updateSection(sectionId, principal.getUserId(), request);
    return ResponseEntity.ok(SuccessResponse.of("Section updated successfully"));
  }

  @PutMapping("/resumes/{resumeId}/sections/reorder")
  public ResponseEntity<SuccessResponse<String>> reorderSections(
      @PathVariable UUID resumeId,
      @Valid @RequestBody SectionReorderRequest request,
      @AuthenticationPrincipal UserPrincipal principal
  ) {
    sectionService.reorderSections(resumeId, principal.getUserId(), request.sectionIds());
    return ResponseEntity.ok(SuccessResponse.of("Sections reordered successfully"));
  }

  @DeleteMapping("/sections/{sectionId}")
  public ResponseEntity<SuccessResponse<Map<String, Object>>> deleteSection(
      @PathVariable UUID sectionId,
      @AuthenticationPrincipal UserPrincipal principal
  ) {
    ResumeSectionResponse deleted = sectionService.deleteSection(sectionId, principal.getUserId());

    return ResponseEntity.ok(SuccessResponse.of(Map.of(
        "id", deleted.id(),
        "type", deleted.type(),
        "title", deleted.title(),
        "message", "Section deleted successfully"
    )));
  }
}
