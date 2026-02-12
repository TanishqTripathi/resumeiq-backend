package com.resumeiq.section.repository;

import com.resumeiq.section.entity.ResumeSection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ResumeSectionRepository extends JpaRepository<ResumeSection, UUID> {

  List<ResumeSection> findByResumeIdOrderByOrderIndex(UUID resumeId);

  long countByResumeId(UUID resumeId);

  void deleteByResumeId(UUID resumeId);

  List<ResumeSection> findByResumeIdOrderByOrderIndexAsc(UUID resumeId);
}
