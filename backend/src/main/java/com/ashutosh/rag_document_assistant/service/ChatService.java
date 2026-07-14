package com.ashutosh.rag_document_assistant.service;

import com.ashutosh.rag_document_assistant.dto.AskRequest;
import com.ashutosh.rag_document_assistant.dto.AskResponse;

public interface ChatService {

    AskResponse ask(AskRequest request);
}
