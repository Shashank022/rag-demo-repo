package com.generativeai.rag_demo.controller;

import com.generativeai.rag_demo.service.EmbeddingService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/embeddings")
public class EmbeddingController {

    private final EmbeddingService embeddingService;

    public EmbeddingController(
            EmbeddingService embeddingService) {

        this.embeddingService = embeddingService;
    }

    @PostMapping("/test")
    public Map<String, Object> testEmbedding(
            @RequestBody Map<String, String> request) {

        String text = request.get("text");

        List<Double> embedding =
                embeddingService.createEmbedding(text);

        Map<String, Object> response = new HashMap<>();

        response.put(
                "dimensions",
                embedding.size()
        );

        response.put(
                "first10Values",
                embedding.subList(
                        0,
                        Math.min(10, embedding.size())
                )
        );

        return response;
    }
}