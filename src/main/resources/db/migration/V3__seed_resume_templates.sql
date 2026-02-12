INSERT INTO resume_templates (
    id,
    name,
    category,
    config,
    active,
    created_at,
    updated_at,
    is_deleted,
    version
) VALUES
      (
          gen_random_uuid(),
          'Modern Clean',
          'Professional',
          '{
            "layout": "single-column",
            "font": { "family": "Inter", "size": "14px" },
            "colors": {
              "primary": "#1f2937",
              "secondary": "#4b5563",
              "accent": "#2563eb"
            },
            "sections": {
              "SUMMARY": { "style": "block" },
              "SKILLS": { "style": "chip" },
              "EXPERIENCE": { "style": "timeline" },
              "EDUCATION": { "style": "list" },
              "CUSTOM": { "style": "block" }
            }
          }'::jsonb,
          true,
          now(),
          now(),
          false,
          0
      ),
      (
          gen_random_uuid(),
          'Minimal White',
          'Minimal',
          '{
            "layout": "single-column",
            "font": { "family": "Roboto", "size": "13px" },
            "colors": {
              "primary": "#000000",
              "secondary": "#444444",
              "accent": "#000000"
            },
            "sections": {
              "SUMMARY": { "style": "block" },
              "SKILLS": { "style": "inline" },
              "EXPERIENCE": { "style": "block" },
              "EDUCATION": { "style": "block" },
              "CUSTOM": { "style": "block" }
            }
          }'::jsonb,
          true,
          now(),
          now(),
          false,
          0
      );
