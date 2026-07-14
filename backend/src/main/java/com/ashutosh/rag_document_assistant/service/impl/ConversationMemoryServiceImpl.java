package com.ashutosh.rag_document_assistant.service.impl;

import com.ashutosh.rag_document_assistant.entity.ChatMessage;
import com.ashutosh.rag_document_assistant.entity.ChatSession;
import com.ashutosh.rag_document_assistant.repository.ChatMessageRepository;
import com.ashutosh.rag_document_assistant.repository.ChatSessionRepository;
import com.ashutosh.rag_document_assistant.service.ConversationMemoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ConversationMemoryServiceImpl implements ConversationMemoryService {

    private final ChatSessionRepository sessionRepository;
    private final ChatMessageRepository messageRepository;

    @Override
    public void saveUserMessage(String sessionId, String message) {
        save(sessionId, "USER", message);
    }

    @Override
    public void saveAssistantMessage(String sessionId, String message) {
        save(sessionId, "ASSISTANT", message);
    }

    @Override
    public List<ChatMessage> getHistory(String sessionId) {
        return messageRepository.findBySessionIdOrderByCreatedAt(sessionId);
    }

    private void save(String sessionId, String role, String content) {

        ChatSession session = sessionRepository.findById(sessionId)
                .orElseGet(() -> {
                    ChatSession s = ChatSession.builder()
                            .id(sessionId)
                            .createdAt(LocalDateTime.now())
                            .build();
                    return sessionRepository.save(s);
                });

        ChatMessage message = ChatMessage.builder()
                .session(session)
                .role(role)
                .content(content)
                .createdAt(LocalDateTime.now())
                .build();

        messageRepository.save(message);
    }
}