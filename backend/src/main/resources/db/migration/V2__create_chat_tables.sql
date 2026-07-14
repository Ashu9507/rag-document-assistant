CREATE TABLE chat_sessions
(
    id VARCHAR(255) PRIMARY KEY,
    created_at TIMESTAMP NOT NULL
);

CREATE TABLE chat_messages
(
    id BIGSERIAL PRIMARY KEY,

    session_id VARCHAR(255) NOT NULL,

    role VARCHAR(20) NOT NULL,

    content TEXT NOT NULL,

    created_at TIMESTAMP NOT NULL,

    CONSTRAINT fk_chat_session
        FOREIGN KEY(session_id)
            REFERENCES chat_sessions(id)
            ON DELETE CASCADE
);