package com.ashutosh.rag_document_assistant.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class VectorRepository {

    private final JdbcTemplate jdbcTemplate;

    public void saveChunk(Long documentId,
                          Integer chunkIndex,
                          String content,
                          String embedding) {

        jdbcTemplate.update("""
                INSERT INTO document_chunks
                (document_id, chunk_index, content, embedding)
                VALUES (?, ?, ?, CAST(? AS vector))
                """,
                documentId,
                chunkIndex,
                content,
                embedding);
    }

    public List<String> search(String embedding) {

        return jdbcTemplate.query("""
            SELECT content
            FROM document_chunks
            ORDER BY embedding <=> CAST(? AS vector)
            LIMIT 5
            """,

                (rs, rowNum) -> rs.getString("content"),

                embedding
        );
    }

}