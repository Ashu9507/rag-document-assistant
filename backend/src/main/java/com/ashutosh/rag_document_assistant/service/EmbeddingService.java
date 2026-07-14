package com.ashutosh.rag_document_assistant.service;

import dev.langchain4j.data.embedding.Embedding;

public interface EmbeddingService {

    Embedding embed(String text);
}
