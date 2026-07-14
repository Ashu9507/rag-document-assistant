package com.ashutosh.rag_document_assistant.service;

import com.ashutosh.rag_document_assistant.dto.DocumentResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface DocumentService {

    DocumentResponse uploadDocument(MultipartFile file);

    List<DocumentResponse> getAllDocuments();

    void deleteDocument(Long id);
}
