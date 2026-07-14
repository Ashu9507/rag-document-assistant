package com.ashutosh.rag_document_assistant.service;

import java.util.List;

public interface TextChunkService {

    List<String> chunkText(String text);
}
