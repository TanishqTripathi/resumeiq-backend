package com.resumeiq.resume.pdf.view;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;

@Getter
@AllArgsConstructor
public class ResumeSectionView {

  private String type;
  private String title;

  // Used for SUMMARY, SKILLS, EXPERIENCE
  private Object content;

  // Used for CUSTOM / unknown sections
  private Map<String, Object> raw;
}
