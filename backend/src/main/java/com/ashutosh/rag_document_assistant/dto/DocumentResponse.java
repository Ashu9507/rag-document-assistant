package com.ashutosh.rag_document_assistant.dto;

import lombok.Builder;

@Builder
public record DocumentResponse(
        Long id,
        String filename,
        Long fileSize,
        String contentType
) {
}
