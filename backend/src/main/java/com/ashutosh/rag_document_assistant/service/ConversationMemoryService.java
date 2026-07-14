package com.ashutosh.rag_document_assistant.service;

import com.ashutosh.rag_document_assistant.entity.ChatMessage;

import java.util.List;

public interface ConversationMemoryService {

    void saveUserMessage(
            String sessionId,
            String message
    );

    void saveAssistantMessage(
            String sessionId,
            String message
    );

    List<ChatMessage> getHistory(
            String sessionId
    );

}
