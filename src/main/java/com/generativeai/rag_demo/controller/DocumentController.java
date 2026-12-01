package com.generativeai.rag_demo.controller;

import com.generativeai.rag_demo.service.DocumentIngestionService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final DocumentIngestionService ingestionService;

    public DocumentController(
            DocumentIngestionService ingestionService) {

        this.ingestionService = ingestionService;
    }

    @PostMapping
    public Map<String, String> ingest(
            @RequestBody Map<String, String> request) {

        String documentName =
                request.get("documentName");

        String content =
                request.get("content");

        ingestionService.ingest(
                documentName,
                content
        );

        return Map.of(
                "message",
                "Document stored successfully"
        );
    }
}