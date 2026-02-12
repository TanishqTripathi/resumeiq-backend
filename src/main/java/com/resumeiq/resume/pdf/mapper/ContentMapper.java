package com.resumeiq.resume.pdf.mapper;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.resumeiq.resume.pdf.constant.SectionType;
import com.resumeiq.resume.pdf.content.*;

import static com.resumeiq.resume.pdf.constant.SectionType.*;

public class ContentMapper {

  private static final ObjectMapper mapper =
      new ObjectMapper();

  public static Object mapContent(
      String type,
      String json
  ) {

    if (json == null || json.isBlank()) {
      return null;
    }

    try {

      SectionType sectionType =
          SectionType.from(type);

      return switch (sectionType) {

        case SUMMARY ->
            mapper.readValue(
                json,
                SummaryContent.class
            );

        case EXPERIENCE ->
            mapper.readValue(
                json,
                ExperienceContent.class
            );

        case PROJECTS ->
            mapper.readValue(
                json,
                ProjectContent.class
            );

        case SKILLS ->
            mapper.readValue(
                json,
                SkillsContent.class
            );

        case EDUCATION ->
            mapper.readValue(
                json,
                EducationContent.class
            );

        case AWARDS ->
            mapper.readValue(
                json,
                AwardsContent.class
            );
      };

    } catch (Exception e) {

      throw new RuntimeException(
          "Failed to deserialize content for type: "
              + type,
          e
      );
    }
  }
}
