package com.generativeai.rag_demo.model;

public record SearchResult(
        Long id,
        String documentName,
        String content,
        Double similarity) {
}