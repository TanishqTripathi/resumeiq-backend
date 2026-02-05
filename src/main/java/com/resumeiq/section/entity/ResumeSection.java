package com.resumeiq.section.entity;

import com.resumeiq.resume.entity.Resume;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "resume_sections")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResumeSection {

  @Id
  @GeneratedValue
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "resume_id", nullable = false)
  private Resume resume;

  @Column(nullable = false)
  private String type; // SUMMARY, SKILLS, CUSTOM

  @Column(nullable = false)
  private String title;

  @Column(columnDefinition = "jsonb", nullable = false)
  private String content;

  @Column(nullable = false)
  private int orderIndex;

  private boolean visible;
  private boolean custom;
}

