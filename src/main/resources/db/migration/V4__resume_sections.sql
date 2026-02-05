CREATE TABLE resume_sections (
                                 id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                                 resume_id UUID NOT NULL,
                                 type VARCHAR(50) NOT NULL,
                                 title VARCHAR(100) NOT NULL,
                                 content JSONB NOT NULL,
                                 order_index INT NOT NULL,
                                 visible BOOLEAN DEFAULT TRUE,
                                 custom BOOLEAN DEFAULT FALSE,
                                 created_at TIMESTAMP DEFAULT NOW(),

                                 CONSTRAINT fk_sections_resume
                                     FOREIGN KEY (resume_id)
                                         REFERENCES resumes(id)
                                         ON DELETE CASCADE
);
