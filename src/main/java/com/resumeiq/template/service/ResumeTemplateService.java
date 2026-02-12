package com.resumeiq.template.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.resumeiq.common.exception.TemplateNotFoundException;
import com.resumeiq.template.dto.response.ResumeTemplateResponse;
import com.resumeiq.template.entity.ResumeTemplate;
import com.resumeiq.template.repository.ResumeTemplateRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class ResumeTemplateService {

  private final ResumeTemplateRepository templateRepository;
  private final ObjectMapper objectMapper;

  public ResumeTemplateService(ResumeTemplateRepository templateRepository,
                               ObjectMapper objectMapper) {
    this.templateRepository = templateRepository;
    this.objectMapper = objectMapper;
  }

  public List<ResumeTemplateResponse> getActiveTemplates() {
    return templateRepository.findByActiveTrue()
        .stream()
        .map(t -> new ResumeTemplateResponse(
            t.getId(),
            t.getName(),
            t.getCategory()
        ))
        .toList();
  }

  public Map<String, Object> getTemplateConfig(UUID templateId) {
    ResumeTemplate template = templateRepository.findById(templateId)
        .orElseThrow(TemplateNotFoundException::new);

    try {
      return objectMapper.readValue(
          template.getConfig(),
          new TypeReference<>() {}
      );
    } catch (Exception e) {
      throw new TemplateNotFoundException();
    }
  }
}

