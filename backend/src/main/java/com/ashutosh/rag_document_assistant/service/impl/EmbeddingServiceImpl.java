package com.ashutosh.rag_document_assistant.service.impl;

import com.ashutosh.rag_document_assistant.service.EmbeddingService;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.EmbeddingModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmbeddingServiceImpl implements EmbeddingService {

    private final EmbeddingModel embeddingModel;

    @Override
    public Embedding embed(String text) {

        return embeddingModel.embed(text).content();

    }
}
