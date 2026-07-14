package com.ashutosh.rag_document_assistant.service.parser;

import org.springframework.web.multipart.MultipartFile;

public interface PdfParser {

    String extractText(MultipartFile file);
}
