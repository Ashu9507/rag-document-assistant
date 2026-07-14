package com.ashutosh.rag_document_assistant.service;

import com.ashutosh.rag_document_assistant.dto.AskRequest;

public interface PromptService {

    String buildPrompt(AskRequest request);
}
