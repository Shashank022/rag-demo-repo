package com.generativeai.rag_demo.controller;

import com.generativeai.rag_demo.model.SearchResult;
import com.generativeai.rag_demo.service.SemanticSearchService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/search")
public class SearchController {

    private final SemanticSearchService searchService;

    public SearchController(
            SemanticSearchService searchService) {

        this.searchService = searchService;
    }

    // GET API
    @GetMapping
    public List<SearchResult> searchGet(
            @RequestParam String question,
            @RequestParam(defaultValue = "3") int topK) {

        return searchService.search(
                question,
                topK
        );
    }

    // POST API
    @PostMapping
    public List<SearchResult> search(
            @RequestBody Map<String, String> request) {

        String question =
                request.get("question");

        return searchService.search(
                question,
                3
        );
    }
}