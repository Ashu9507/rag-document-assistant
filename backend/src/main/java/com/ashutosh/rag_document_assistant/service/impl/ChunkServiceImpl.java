package com.ashutosh.rag_document_assistant.service.impl;

import dev.langchain4j.data.document.Document;
import com.ashutosh.rag_document_assistant.service.ChunkService;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.data.segment.TextSegment;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChunkServiceImpl implements ChunkService {

    @Override
    public List<TextSegment> split(String text) {

        Document document = Document.from(text);
        DocumentSplitter splitter = DocumentSplitters.recursive(500, 100);

        return splitter.split( document);
    }
}
