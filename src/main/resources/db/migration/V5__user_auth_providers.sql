CREATE TABLE user_auth_providers (
                                     id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                                     user_id UUID NOT NULL,
                                     provider VARCHAR(50) NOT NULL,
                                     provider_user_id VARCHAR(255) NOT NULL,
                                     created_at TIMESTAMP DEFAULT NOW(),

                                     CONSTRAINT fk_provider_user
                                         FOREIGN KEY (user_id)
                                             REFERENCES users(id)
                                             ON DELETE CASCADE,

                                     CONSTRAINT uq_provider_user UNIQUE (provider, provider_user_id)
);
