package com.resumeiq.section.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.resumeiq.common.exception.*;
import com.resumeiq.resume.entity.Resume;
import com.resumeiq.resume.repository.ResumeRepository;
import com.resumeiq.section.dto.request.ResumeSectionCreateRequest;
import com.resumeiq.section.dto.request.ResumeSectionUpdateRequest;
import com.resumeiq.section.dto.response.ResumeSectionResponse;
import com.resumeiq.section.entity.ResumeSection;
import com.resumeiq.section.repository.ResumeSectionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ResumeSectionService {

  private final ResumeRepository resumeRepository;
  private final ResumeSectionRepository sectionRepository;
  private final ObjectMapper objectMapper;

  public ResumeSectionService(
      ResumeRepository resumeRepository,
      ResumeSectionRepository sectionRepository,
      ObjectMapper objectMapper
  ) {
    this.resumeRepository = resumeRepository;
    this.sectionRepository = sectionRepository;
    this.objectMapper = objectMapper;
  }

  public UUID addSection(UUID resumeId, UUID userId, ResumeSectionCreateRequest request) {

    Resume resume = resumeRepository.findByIdAndUserId(resumeId, userId)
        .orElseThrow(ResumeNotFoundException::new);

    int orderIndex = (int) sectionRepository.countByResumeId(resumeId) + 1;

    String jsonContent;
    try {
      jsonContent = objectMapper.writeValueAsString(request.content());
    } catch (Exception e) {
      throw new BadRequestException("Invalid section content");
    }

    ResumeSection section = ResumeSection.builder()
        .resume(resume)
        .type(request.type())
        .title(request.title())
        .content(jsonContent)
        .orderIndex(orderIndex)
        .visible(true)
        .custom("CUSTOM".equalsIgnoreCase(request.type()))
        .build();

    sectionRepository.save(section);
    return section.getId();
  }

  public List<ResumeSectionResponse> getSections(UUID resumeId, UUID userId) {

    resumeRepository.findByIdAndUserId(resumeId, userId)
        .orElseThrow(ResumeNotFoundException::new);

    return sectionRepository.findByResumeIdOrderByOrderIndex(resumeId)
        .stream()
        .map(section -> new ResumeSectionResponse(
            section.getId(),
            section.getType(),
            section.getTitle(),
            section.getContent(),
            section.getOrderIndex(),
            section.isVisible(),
            section.isCustom()
        ))
        .toList();
  }


  public void updateSection(
      UUID sectionId,
      UUID userId,
      ResumeSectionUpdateRequest request
  ) {

    ResumeSection section = sectionRepository.findById(sectionId)
        .orElseThrow(SectionNotFoundException::new);

    // Ownership check
    if (!section.getResume().getUser().getId().equals(userId)) {
      throw new UnauthorizedException();
    }

    if (request.title() != null) {
      section.setTitle(request.title());
    }

    if (request.content() != null) {
      try {
        String jsonContent =
            objectMapper.writeValueAsString(request.content());
        section.setContent(jsonContent);
      } catch (Exception e) {
        throw new BadRequestException("Invalid section content");
      }
    }

    if (request.visible() != null) {
      section.setVisible(request.visible());
    }

    sectionRepository.save(section);
  }

  @Transactional
  public void reorderSections(UUID resumeId, UUID userId, List<UUID> orderedSectionIds) {

    resumeRepository.findByIdAndUserId(resumeId, userId)
        .orElseThrow(SectionNotFoundException::new);

    List<ResumeSection> sections =
        sectionRepository.findByResumeIdOrderByOrderIndex(resumeId);

    Map<UUID, ResumeSection> sectionMap = sections.stream()
        .collect(Collectors.toMap(ResumeSection::getId, s -> s));

    for (int i = 0; i < orderedSectionIds.size(); i++) {
      ResumeSection section = sectionMap.get(orderedSectionIds.get(i));
      if (section != null) {
        section.setOrderIndex(i + 1);
      }
    }

    sectionRepository.saveAll(sections); // ✅ IMPORTANT
  }

  public ResumeSectionResponse deleteSection(UUID sectionId, UUID userId) {

    ResumeSection section = sectionRepository.findById(sectionId)
        .orElseThrow(SectionNotFoundException::new);

    if (!section.getResume().getUser().getId().equals(userId)) {
      throw new SectionNotFoundException();
    }

    ResumeSectionResponse response = new ResumeSectionResponse(
        section.getId(),
        section.getType(),
        section.getTitle(),
        section.getContent(),
        section.getOrderIndex(),
        section.isVisible(),
        section.isCustom()
    );

    sectionRepository.delete(section);

    return response;
  }
}
