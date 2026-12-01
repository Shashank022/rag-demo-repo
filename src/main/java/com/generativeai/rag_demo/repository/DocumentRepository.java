package com.generativeai.rag_demo.repository;

import com.generativeai.rag_demo.model.SearchResult;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DocumentRepository {

    private final JdbcTemplate jdbcTemplate;

    public DocumentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(
            String documentName,
            String content,
            List<Double> embedding) {

        String vector = toVectorString(embedding);

        String sql = """
                INSERT INTO document_chunks
                (document_name, content, embedding)
                VALUES (?, ?, ?::vector)
                """;

        jdbcTemplate.update(
                sql,
                documentName,
                content,
                vector
        );
    }

    public List<SearchResult> search(
            List<Double> queryEmbedding,
            int topK) {

        String vector = toVectorString(queryEmbedding);

        String sql = """
                SELECT
                    id,
                    document_name,
                    content,
                    1 - (embedding <=> ?::vector) AS similarity
                FROM document_chunks
                ORDER BY embedding <=> ?::vector
                LIMIT ?
                """;

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new SearchResult(
                        rs.getLong("id"),
                        rs.getString("document_name"),
                        rs.getString("content"),
                        rs.getDouble("similarity")
                ),
                vector,
                vector,
                topK
        );
    }

    private String toVectorString(List<Double> embedding) {
        return embedding.toString();
    }
}