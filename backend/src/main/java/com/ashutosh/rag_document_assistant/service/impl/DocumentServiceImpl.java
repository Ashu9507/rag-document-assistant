package com.ashutosh.rag_document_assistant.service.impl;

import com.ashutosh.rag_document_assistant.dto.DocumentResponse;
import com.ashutosh.rag_document_assistant.entity.Document;
import com.ashutosh.rag_document_assistant.repository.DocumentRepository;
import com.ashutosh.rag_document_assistant.repository.VectorRepository;
import com.ashutosh.rag_document_assistant.service.DocumentService;
import com.ashutosh.rag_document_assistant.service.EmbeddingService;
import com.ashutosh.rag_document_assistant.service.TextChunkService;
import com.ashutosh.rag_document_assistant.service.parser.PdfParser;
import dev.langchain4j.data.embedding.Embedding;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DocumentServiceImpl implements DocumentService {

    private final DocumentRepository documentRepository;
    private final PdfParser pdfParser;
    private final TextChunkService textChunkService;
    private final EmbeddingService embeddingService;
    private final VectorRepository vectorRepository;

    @Override
    public DocumentResponse uploadDocument(MultipartFile file) {

        if (file.isEmpty()) {
            throw new RuntimeException("File is Empty");
        }

        String text = pdfParser.extractText(file);

        Document document = Document.builder()
                .filename(file.getOriginalFilename())
                .contentType(file.getContentType())
                .fileSize(file.getSize())
                .uploadedAt(LocalDateTime.now())
                .extractedText(text)
                .build();

        documentRepository.save(document);

        List<String> chunks = textChunkService.chunkText(text);

        int index = 0;
        for (String chunk : chunks) {
            Embedding embedding = embeddingService.embed(chunk);
            String vector = Arrays.toString(embedding.vector());
            vectorRepository.saveChunk(
                    document.getId(),
                    index++,
                    chunk,
                    vector);
        }

        return DocumentResponse.builder()
                .id(document.getId())
                .filename(document.getFilename())
                .fileSize(document.getFileSize())
                .contentType(document.getContentType())
                .build();
    }

    @Override
    public List<DocumentResponse> getAllDocuments() {
        return documentRepository.findAll()
                .stream()
                .map(document -> DocumentResponse.builder()
                        .id(document.getId())
                        .filename(document.getFilename())
                        .contentType(document.getContentType())
                        .fileSize(document.getFileSize())
                        .build())
                .toList();
    }

    @Override
    @Transactional
    public void deleteDocument(Long id) {

        Document document = documentRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Document not found"));

        documentRepository.delete(document);
    }
}
