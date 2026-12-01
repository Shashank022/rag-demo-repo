package com.generativeai.rag_demo.service;

import com.generativeai.rag_demo.model.SearchResult;
import com.generativeai.rag_demo.repository.DocumentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SemanticSearchService {

    private final EmbeddingService embeddingService;
    private final DocumentRepository documentRepository;

    public SemanticSearchService(
            EmbeddingService embeddingService,
            DocumentRepository documentRepository) {

        this.embeddingService = embeddingService;
        this.documentRepository = documentRepository;
    }

    public List<SearchResult> search(
            String question,
            int topK) {

        // Step 1: Convert question into embedding
        List<Double> queryEmbedding =
                embeddingService.createEmbedding(question);

        // Step 2: Search PostgreSQL using cosine similarity
        return documentRepository.search(
                queryEmbedding,
                topK
        );
    }
}