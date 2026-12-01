package com.generativeai.rag_demo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class EmbeddingService {

    private final RestClient restClient;
    private final String embeddingModel;

    public EmbeddingService(
            @Value("${openai.api-key}") String apiKey,
            @Value("${openai.embedding-model}") String embeddingModel) {

        this.embeddingModel = embeddingModel;

        this.restClient = RestClient.builder()
                .baseUrl("https://api.openai.com")
                .defaultHeader(
                        HttpHeaders.AUTHORIZATION,
                        "Bearer " + apiKey
                )
                .defaultHeader(
                        HttpHeaders.CONTENT_TYPE,
                        MediaType.APPLICATION_JSON_VALUE
                )
                .build();
    }

    public List<Double> createEmbedding(String text) {

        EmbeddingRequest request =
                new EmbeddingRequest(
                        text,
                        embeddingModel
                );

        EmbeddingResponse response =
                restClient.post()
                        .uri("/v1/embeddings")
                        .body(request)
                        .retrieve()
                        .body(EmbeddingResponse.class);

        if (response == null ||
                response.data() == null ||
                response.data().isEmpty()) {

            throw new RuntimeException(
                    "No embedding returned from OpenAI"
            );
        }

        return response.data()
                .get(0)
                .embedding();
    }


    private record EmbeddingRequest(
            String input,
            String model
    ) {
    }


    private record EmbeddingResponse(
            List<EmbeddingData> data
    ) {
    }


    private record EmbeddingData(
            List<Double> embedding
    ) {
    }
}