CREATE TABLE resumes (
                         id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                         user_id UUID NOT NULL,
                         template_id UUID NOT NULL,
                         title VARCHAR(100) NOT NULL,
                         version INT DEFAULT 1,
                         created_at TIMESTAMP DEFAULT NOW(),
                         updated_at TIMESTAMP DEFAULT NOW(),

                         CONSTRAINT fk_resumes_user
                             FOREIGN KEY (user_id)
                                 REFERENCES users(id)
                                 ON DELETE CASCADE,

                         CONSTRAINT fk_resumes_template
                             FOREIGN KEY (template_id)
                                 REFERENCES resume_templates(id)
);
