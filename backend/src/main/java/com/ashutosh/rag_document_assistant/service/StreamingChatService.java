package com.ashutosh.rag_document_assistant.service;

import com.ashutosh.rag_document_assistant.dto.AskRequest;

import java.io.OutputStream;

public interface StreamingChatService {

    void stream(AskRequest request, OutputStream outputStream) throws InterruptedException;
}
