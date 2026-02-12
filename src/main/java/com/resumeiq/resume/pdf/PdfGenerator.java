package com.resumeiq.resume.pdf;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;

@Component
public class PdfGenerator {

  public byte[] generate(String html) {
    try (ByteArrayOutputStream os = new ByteArrayOutputStream()) {

      PdfRendererBuilder builder = new PdfRendererBuilder();
      builder.useFastMode();
      builder.withHtmlContent(html, null);
      builder.toStream(os);
      builder.run();

      return os.toByteArray();

    } catch (Exception e) {
      throw new RuntimeException("Failed to generate PDF", e);
    }
  }
}

