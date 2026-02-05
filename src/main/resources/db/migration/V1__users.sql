CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE users (
                       id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                       email VARCHAR(255) NOT NULL UNIQUE,
                       password_hash TEXT,
                       full_name VARCHAR(255),
                       created_at TIMESTAMP DEFAULT NOW()
);
