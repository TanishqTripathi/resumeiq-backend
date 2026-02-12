package com.resumeiq.resume.pdf.content;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExperienceItem {
  private String company;
  private String role;
  private String startDate;
  private String endDate;
  private String description;

  private List<String> bullets;
}
