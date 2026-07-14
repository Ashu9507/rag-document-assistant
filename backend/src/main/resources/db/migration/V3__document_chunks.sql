CREATE TABLE document_chunks
(
    id BIGSERIAL PRIMARY KEY,

    document_id BIGINT NOT NULL,

    chunk_index INT,

    content TEXT,

    embedding VECTOR(768),

    CONSTRAINT fk_document
        FOREIGN KEY(document_id)
            REFERENCES documents(id)
            ON DELETE CASCADE
);