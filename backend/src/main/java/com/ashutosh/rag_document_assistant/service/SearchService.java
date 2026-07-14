package com.ashutosh.rag_document_assistant.service;

import com.ashutosh.rag_document_assistant.entity.DocumentChunk;

import java.util.List;

public interface SearchService {

    List<DocumentChunk> search(String question);
}
