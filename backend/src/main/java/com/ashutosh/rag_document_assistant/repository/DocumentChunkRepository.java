package com.ashutosh.rag_document_assistant.repository;

import com.ashutosh.rag_document_assistant.entity.DocumentChunk;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocumentChunkRepository extends JpaRepository<DocumentChunk, Long> {

        @Query(value = """
            SELECT *
            FROM document_chunks
            ORDER BY embedding <=> CAST(:embedding AS vector)
            LIMIT 5
            """,
                nativeQuery = true)
        List<DocumentChunk> findNearest(@Param("embedding") String embedding);
}
