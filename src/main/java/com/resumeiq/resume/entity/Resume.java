package com.resumeiq.resume.entity;

import com.resumeiq.template.entity.ResumeTemplate;
import com.resumeiq.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "resumes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Resume {

  @Id
  @GeneratedValue
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "template_id", nullable = false)
  private ResumeTemplate template;

  @Column(nullable = false)
  private String title;

  private int version;

  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
}
