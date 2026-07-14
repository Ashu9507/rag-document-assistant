package com.ashutosh.rag_document_assistant.service.impl;

import com.ashutosh.rag_document_assistant.entity.DocumentChunk;
import com.ashutosh.rag_document_assistant.repository.DocumentChunkRepository;
import com.ashutosh.rag_document_assistant.service.EmbeddingService;
import com.ashutosh.rag_document_assistant.service.SearchService;
import com.pgvector.PGvector;
import dev.langchain4j.data.embedding.Embedding;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SearchServiceImpl implements SearchService {

    private final EmbeddingService embeddingService;
    private final DocumentChunkRepository repository;
    @Override
    public List<DocumentChunk> search(String question) {

        Embedding embedding = embeddingService.embed(question);
        PGvector vector = new PGvector(embedding.vector());
        return repository.findNearest(vector.toString());
    }
}
