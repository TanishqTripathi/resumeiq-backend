package com.resumeiq.resume.service;

import com.resumeiq.common.exception.ResumeNotFoundException;
import com.resumeiq.common.exception.TemplateNotFoundException;
import com.resumeiq.common.exception.UserNotFoundException;
import com.resumeiq.resume.dto.request.ResumeCreateRequest;
import com.resumeiq.resume.dto.response.ResumeResponse;
import com.resumeiq.resume.entity.Resume;
import com.resumeiq.resume.pdf.PdfGenerator;
import com.resumeiq.resume.pdf.ResumeHtmlRenderer;
import com.resumeiq.resume.pdf.mapper.ResumePdfMapper;
import com.resumeiq.resume.pdf.view.ResumeSectionView;
import com.resumeiq.resume.repository.ResumeRepository;
import com.resumeiq.section.entity.ResumeSection;
import com.resumeiq.section.repository.ResumeSectionRepository;
import com.resumeiq.template.entity.ResumeTemplate;
import com.resumeiq.template.repository.ResumeTemplateRepository;
import com.resumeiq.user.entity.User;
import com.resumeiq.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ResumeService {

  private final ResumeRepository resumeRepository;
  private final ResumeTemplateRepository templateRepository;
  private final UserRepository userRepository;
  private final ResumeSectionRepository resumeSectionRepository;
  private final ResumeHtmlRenderer resumeHtmlRenderer;
  private final PdfGenerator pdfGenerator;
  private final ResumePdfMapper resumePdfMapper;

  public ResumeService(
      ResumeRepository resumeRepository,
      ResumeTemplateRepository templateRepository,
      UserRepository userRepository,
      ResumeSectionRepository resumeSectionRepository,
      ResumeHtmlRenderer resumeHtmlRenderer,
      PdfGenerator pdfGenerator,
      ResumePdfMapper resumePdfMapper
  ) {
    this.resumeRepository = resumeRepository;
    this.templateRepository = templateRepository;
    this.userRepository = userRepository;
    this.resumeSectionRepository = resumeSectionRepository;
    this.resumeHtmlRenderer = resumeHtmlRenderer;
    this.pdfGenerator = pdfGenerator;
    this.resumePdfMapper = resumePdfMapper;
  }

  public UUID createResume(UUID userId, ResumeCreateRequest request) {

    User user = userRepository.findById(userId)
        .orElseThrow(UserNotFoundException::new);

    ResumeTemplate template = templateRepository.findById(request.templateId())
        .orElseThrow(TemplateNotFoundException::new);

    Resume resume = Resume.builder()
        .user(user)
        .template(template)
        .title(request.title())
        .build();

    resumeRepository.save(resume);

    return resume.getId();
  }

  public List<ResumeResponse> getUserResumes(UUID userId) {

    return resumeRepository.findByUserId(userId)
        .stream()
        .map(resume -> new ResumeResponse(
            resume.getId(),
            resume.getTitle(),
            resume.getTemplate().getName()
        ))
        .toList();
  }

  public ResumeResponse deleteResume(UUID resumeId, UUID userId) {

    Resume resume = resumeRepository.findByIdAndUserId(resumeId, userId)
        .orElseThrow(ResumeNotFoundException::new);

    ResumeResponse response = new ResumeResponse(
        resume.getId(),
        resume.getTitle(),
        resume.getTemplate().getName()
    );

    resumeRepository.delete(resume);

    return response;
  }

  public byte[] generateResumePdf(UUID resumeId, UUID userId) {

    Resume resume = resumeRepository
        .findByIdAndUserId(resumeId, userId)
        .orElseThrow(ResumeNotFoundException::new);

    ResumeTemplate template = resume.getTemplate();

    List<ResumeSection> sections =
        resumeSectionRepository.findByResumeIdOrderByOrderIndexAsc(resumeId);

    List<ResumeSectionView> sectionViews =
        sections.stream()
            .map(resumePdfMapper::map)
            .toList();

    String html = resumeHtmlRenderer.render(
        resume.getTemplate().getName(),
        resume,
        sectionViews
    );

    return pdfGenerator.generate(html);
  }
}
