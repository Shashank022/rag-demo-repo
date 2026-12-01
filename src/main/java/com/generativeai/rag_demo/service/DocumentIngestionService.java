package com.generativeai.rag_demo.service;

import com.generativeai.rag_demo.repository.DocumentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentIngestionService {

    private final EmbeddingService embeddingService;
    private final DocumentRepository documentRepository;

    public DocumentIngestionService(
            EmbeddingService embeddingService,
            DocumentRepository documentRepository) {

        this.embeddingService = embeddingService;
        this.documentRepository = documentRepository;
    }

    public void ingest(
            String documentName,
            String content) {

        List<Double> embedding =
                embeddingService.createEmbedding(content);

        documentRepository.save(
                documentName,
                content,
                embedding
        );
    }
}