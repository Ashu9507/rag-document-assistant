package com.ashutosh.rag_document_assistant.repository;

import com.ashutosh.rag_document_assistant.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {
}
