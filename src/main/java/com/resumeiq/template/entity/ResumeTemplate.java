package com.resumeiq.template.entity;

import com.resumeiq.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.UUID;

@Entity
@Table(name = "resume_templates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResumeTemplate extends BaseEntity {

  @Column(nullable = false)
  private String name;

  private String category;

  @Column(name = "file_name", nullable = false)
  private String fileName;

  @JdbcTypeCode(SqlTypes.JSON)
  @Column(columnDefinition = "jsonb", nullable = false)
  private String config;

  private boolean active;
}
