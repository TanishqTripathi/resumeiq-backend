package com.resumeiq.resume.pdf;

import com.resumeiq.resume.entity.Resume;
import com.resumeiq.resume.pdf.mapper.ContentMapper;
import com.resumeiq.resume.pdf.view.ResumeSectionView;
import com.resumeiq.section.entity.ResumeSection;
import org.springframework.stereotype.Component;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import java.util.List;

@Component
public class ResumeHtmlRenderer {

  private final SpringTemplateEngine templateEngine;

  public ResumeHtmlRenderer(SpringTemplateEngine templateEngine) {
    this.templateEngine = templateEngine;
  }

  public String render(
      String templateName,
      Resume resume,
      List<ResumeSectionView> sections
  ) {

    Context context = new Context();
    context.setVariable("resume", resume);
    context.setVariable("sections", sections);

    return templateEngine.process(
        "resume/" + templateName.toLowerCase().replace(" ", "-"),
        context
    );
  }

  public List<ResumeSection> mapSections(
      List<ResumeSection> sections
  ) {

    for (ResumeSection sec : sections) {

      Object mappedContent =
          ContentMapper.mapContent(
              sec.getType(),
              sec.getContent()
          );

      sec.setContent(mappedContent);
    }

    return sections;
  }

}
