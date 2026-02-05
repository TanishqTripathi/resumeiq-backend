CREATE TABLE resume_templates (
                                  id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                                  name VARCHAR(100) NOT NULL,
                                  category VARCHAR(50),
                                  version VARCHAR(20),
                                  config JSONB NOT NULL,
                                  active BOOLEAN DEFAULT TRUE,
                                  created_at TIMESTAMP DEFAULT NOW()
);
