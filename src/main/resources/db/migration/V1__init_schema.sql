-- Enable UUID generation
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

------------------------------------------------
-- USERS
------------------------------------------------
CREATE TABLE users (
                       id UUID PRIMARY KEY,

                       email VARCHAR(255) NOT NULL UNIQUE,
                       full_name VARCHAR(255) NOT NULL,
                       password_hash VARCHAR(255) NOT NULL,
                       enabled BOOLEAN DEFAULT TRUE,

                       created_at TIMESTAMP NOT NULL,
                       updated_at TIMESTAMP NOT NULL,
                       created_by UUID,
                       updated_by UUID,
                       is_deleted BOOLEAN DEFAULT FALSE,
                       version BIGINT NOT NULL
);

------------------------------------------------
-- RESUME TEMPLATES
------------------------------------------------
CREATE TABLE resume_templates (
                                  id UUID PRIMARY KEY,

                                  name VARCHAR(255) NOT NULL,
                                  category VARCHAR(100),
                                  config JSONB NOT NULL,
                                  active BOOLEAN DEFAULT TRUE,

                                  created_at TIMESTAMP NOT NULL,
                                  updated_at TIMESTAMP NOT NULL,
                                  created_by UUID,
                                  updated_by UUID,
                                  is_deleted BOOLEAN DEFAULT FALSE,
                                  version BIGINT NOT NULL
);

------------------------------------------------
-- RESUMES
------------------------------------------------
CREATE TABLE resumes (
                         id UUID PRIMARY KEY,

                         user_id UUID NOT NULL,
                         template_id UUID NOT NULL,
                         title VARCHAR(255) NOT NULL,

                         created_at TIMESTAMP NOT NULL,
                         updated_at TIMESTAMP NOT NULL,
                         created_by UUID,
                         updated_by UUID,
                         is_deleted BOOLEAN DEFAULT FALSE,
                         version BIGINT NOT NULL,

                         CONSTRAINT fk_resumes_user
                             FOREIGN KEY (user_id)
                                 REFERENCES users (id),

                         CONSTRAINT fk_resumes_template
                             FOREIGN KEY (template_id)
                                 REFERENCES resume_templates (id)
);

------------------------------------------------
-- RESUME SECTIONS
------------------------------------------------
CREATE TABLE resume_sections (
                                 id UUID PRIMARY KEY,

                                 resume_id UUID NOT NULL,
                                 type VARCHAR(50) NOT NULL,
                                 title VARCHAR(255) NOT NULL,
                                 content JSONB NOT NULL,
                                 order_index INT NOT NULL,
                                 visible BOOLEAN DEFAULT TRUE,
                                 custom BOOLEAN DEFAULT FALSE,

                                 created_at TIMESTAMP NOT NULL,
                                 updated_at TIMESTAMP NOT NULL,
                                 created_by UUID,
                                 updated_by UUID,
                                 is_deleted BOOLEAN DEFAULT FALSE,
                                 version BIGINT NOT NULL,

                                 CONSTRAINT fk_sections_resume
                                     FOREIGN KEY (resume_id)
                                         REFERENCES resumes (id)
);

------------------------------------------------
-- USER AUTH PROVIDERS
------------------------------------------------
CREATE TABLE user_auth_providers (
                                     id UUID PRIMARY KEY,

                                     user_id UUID NOT NULL,
                                     provider VARCHAR(50) NOT NULL,
                                     provider_user_id VARCHAR(255) NOT NULL,

                                     created_at TIMESTAMP NOT NULL,
                                     updated_at TIMESTAMP NOT NULL,
                                     created_by UUID,
                                     updated_by UUID,
                                     is_deleted BOOLEAN DEFAULT FALSE,
                                     version BIGINT NOT NULL,

                                     CONSTRAINT fk_auth_user
                                         FOREIGN KEY (user_id)
                                             REFERENCES users (id),

                                     CONSTRAINT uq_provider_user UNIQUE (provider, provider_user_id)
);
