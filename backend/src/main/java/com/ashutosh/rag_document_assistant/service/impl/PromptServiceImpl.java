package com.ashutosh.rag_document_assistant.service.impl;

import com.ashutosh.rag_document_assistant.dto.AskRequest;
import com.ashutosh.rag_document_assistant.entity.ChatMessage;
import com.ashutosh.rag_document_assistant.entity.DocumentChunk;
import com.ashutosh.rag_document_assistant.service.ConversationMemoryService;
import com.ashutosh.rag_document_assistant.service.PromptService;
import com.ashutosh.rag_document_assistant.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PromptServiceImpl implements PromptService {

    private final SearchService searchService;
    private final ConversationMemoryService memoryService;

    @Override
    public String buildPrompt(AskRequest request) {
        List<DocumentChunk> chunks = searchService.search(request.getQuestion());
        String context = chunks.stream()
                .map(DocumentChunk::getContent)
                .collect(Collectors.joining("\n\n"));

        List<ChatMessage> history = memoryService.getHistory(request.getSessionId());

        String conversation = history.stream()
                .map(m->m.getRole()+": "+m.getContent())
                .collect(Collectors.joining("\n"));

        return """
You are an AI assistant.

Use ONLY the provided document context.

Whenever you answer, mention the source document name.

If multiple sources are used, list them.

If the answer cannot be found, reply:

"I couldn't find this information in the uploaded documents."

-------------------------------------

Conversation

%s

-------------------------------------

Document Context

%s

-------------------------------------

Question

%s
"""
                .formatted(
                        conversation,
                        context,
                        request.getQuestion()
                );
    }
}
