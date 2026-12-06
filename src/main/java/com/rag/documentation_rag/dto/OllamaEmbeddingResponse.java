package com.rag.documentation_rag.dto;

import lombok.Value;

import java.util.List;

@Value
public class OllamaEmbeddingResponse {
    String model;
    List<List<Double>>embeddings;
}
