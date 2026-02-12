package com.resumeiq.resume.pdf.content;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class SkillsContent {

  private List<String> primary;
  private List<String> secondary;
  private Map<String, String> level;
}
