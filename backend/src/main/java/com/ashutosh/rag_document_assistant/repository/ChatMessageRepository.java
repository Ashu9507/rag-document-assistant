package com.ashutosh.rag_document_assistant.repository;

import com.ashutosh.rag_document_assistant.entity.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatMessageRepository
        extends JpaRepository<ChatMessage,Long> {

    List<ChatMessage> findBySessionIdOrderByCreatedAt(String sessionId);

}
