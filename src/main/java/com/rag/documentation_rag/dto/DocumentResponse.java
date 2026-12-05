package com.rag.documentation_rag.dto;

import lombok.Value;

@Value
public class DocumentResponse {
    String documentId;
    String fileName;
    String status;
    int totalCharacters;
}
