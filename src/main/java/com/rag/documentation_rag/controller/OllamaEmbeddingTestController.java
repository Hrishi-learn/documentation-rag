package com.rag.documentation_rag.controller;

import com.rag.documentation_rag.dto.OllamaEmbeddingResponse;
import com.rag.documentation_rag.service.OllamaEmbeddingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/embedding")
public class OllamaEmbeddingTestController {
    private final OllamaEmbeddingService ollamaEmbeddingService;

    @PostMapping("/")
    public ResponseEntity<OllamaEmbeddingResponse> embedding(@RequestParam("text")String text){
        OllamaEmbeddingResponse response = ollamaEmbeddingService.embeddingService(text);

        return ResponseEntity.ok(response);
    }
}
