package com.resumeiq.template.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "resume_templates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResumeTemplate {

  @Id
  @GeneratedValue
  private UUID id;

  @Column(nullable = false)
  private String name;

  private String category;

  private String version;

  @Column(columnDefinition = "jsonb", nullable = false)
  private String config;

  private boolean active;
}
