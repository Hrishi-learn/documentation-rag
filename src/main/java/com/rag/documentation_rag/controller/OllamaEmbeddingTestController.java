package com.rag.documentation_rag.controller;

import com.rag.documentation_rag.dto.OllamaEmbeddingResponse;
import com.rag.documentation_rag.service.OllamaEmbeddingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/embedding")
public class OllamaEmbeddingTestController {
    private final OllamaEmbeddingService ollamaEmbeddingService;

    @PostMapping("/")
    public ResponseEntity<OllamaEmbeddingResponse> embedding(@RequestParam("text")List<String>texts){
        OllamaEmbeddingResponse response = ollamaEmbeddingService.embeddingService(texts);

        return ResponseEntity.ok(response);
    }
}
