ALTER TABLE resume_templates
    ADD COLUMN file_name VARCHAR(100) NOT NULL DEFAULT 'modern-clean';

UPDATE resume_templates
SET file_name = 'modern-clean'
WHERE name = 'Modern Clean';

UPDATE resume_templates
SET file_name = 'exact-clean'
WHERE name = 'Exact Clean';
