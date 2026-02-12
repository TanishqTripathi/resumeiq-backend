INSERT INTO resume_templates (
    id,
    name,
    category,
    file_name,
    config,
    active,
    created_at,
    updated_at,
    created_by,
    updated_by,
    is_deleted,
    version
)
VALUES (
           gen_random_uuid(),
           'Exact Clean',
           'Professional',
           'exact-clean',
           '{}'::jsonb,
           true,
           now(),
           now(),
           NULL,
           NULL,
           false,
           0
       );
