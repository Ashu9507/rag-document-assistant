package com.ashutosh.rag_document_assistant.repository;

import com.ashutosh.rag_document_assistant.entity.ChatSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatSessionRepository
        extends JpaRepository<ChatSession,String> {
}
