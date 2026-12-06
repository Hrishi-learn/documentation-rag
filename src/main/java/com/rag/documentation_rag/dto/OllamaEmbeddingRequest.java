package com.rag.documentation_rag.dto;

import lombok.Value;

import java.util.List;

@Value
public class OllamaEmbeddingRequest {
    String model;
    List<String> input;
}
