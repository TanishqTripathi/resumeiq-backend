package com.resumeiq.resume.pdf.view;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class ResumePdfView {

  private String fullName;
  private String email;
  private String phone;
  private String linkedin;
  private String github;

  private List<Object> sections;
}
