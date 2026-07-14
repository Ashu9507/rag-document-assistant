CREATE EXTENSION IF NOT EXISTS vector;

CREATE TABLE documents
(
    id BIGSERIAL PRIMARY KEY,

    file_name VARCHAR(255),

    content_type VARCHAR(100),

    file_size BIGINT,

    uploaded_at TIMESTAMP,

    extracted_text TEXT
);