package com.resumeiq.resume.pdf.constant;

public enum SectionType {

  SUMMARY,
  EXPERIENCE,
  PROJECTS,
  SKILLS,
  EDUCATION,
  AWARDS;

  public static SectionType from(String value) {
    return SectionType.valueOf(
        value.toUpperCase()
    );
  }
}
