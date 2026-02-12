package com.resumeiq.resume.pdf.mapper;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.resumeiq.resume.pdf.content.*;
import com.resumeiq.resume.pdf.view.ResumeSectionView;
import com.resumeiq.section.entity.ResumeSection;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ResumePdfMapper {

  private final ObjectMapper objectMapper;

  public ResumePdfMapper(ObjectMapper objectMapper) {
    this.objectMapper = objectMapper;
  }

  public ResumeSectionView map(ResumeSection section) {

    try {
      return switch (section.getType()) {

        case "SUMMARY" -> new ResumeSectionView(
            section.getType(),
            section.getTitle(),
            objectMapper.readValue(
                section.getContent(),
                SummaryContent.class
            ),
            null
        );

        case "SKILLS" -> new ResumeSectionView(
            section.getType(),
            section.getTitle(),
            objectMapper.readValue(
                section.getContent(),
                SkillsContent.class
            ),
            null
        );

        case "EXPERIENCE" -> new ResumeSectionView(
            section.getType(),
            section.getTitle(),
            objectMapper.readValue(
                section.getContent(),
                ExperienceContent.class
            ),
            null
        );

        default -> new ResumeSectionView(
            section.getType(),
            section.getTitle(),
            null,
            objectMapper.readValue(
                section.getContent(),
                new TypeReference<Map<String, Object>>() {}
            )
        );
      };

    } catch (Exception e) {
      throw new RuntimeException(
          "Invalid section content for type: " + section.getType(),
          e
      );
    }
  }
}
