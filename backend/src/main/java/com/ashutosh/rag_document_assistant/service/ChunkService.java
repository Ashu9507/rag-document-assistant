package com.ashutosh.rag_document_assistant.service;

import dev.langchain4j.data.segment.TextSegment;

import java.util.List;

public interface ChunkService {

    List<TextSegment> split(String text);
}
