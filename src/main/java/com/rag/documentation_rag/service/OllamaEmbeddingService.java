package com.rag.documentation_rag.service;

import com.rag.documentation_rag.dto.OllamaEmbeddingRequest;
import com.rag.documentation_rag.dto.OllamaEmbeddingResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OllamaEmbeddingService {
    private final ChunkingService chunkingService;
    private static final String model = "nomic-embed-text";
    private final RestClient restClient;

    public OllamaEmbeddingResponse embeddingService(String text){
        List<String> chunks = chunkingService.getChunks(text);
        List<String>modifiedChunks = new ArrayList<>();

        for(String chunk: chunks){
            modifiedChunks.add("search_document: " + chunk);
        }

        OllamaEmbeddingRequest request = new OllamaEmbeddingRequest(model,modifiedChunks);

        OllamaEmbeddingResponse response = restClient.post().uri("api/embed").contentType(MediaType.APPLICATION_JSON)
                .body(request).retrieve().requiredBody(OllamaEmbeddingResponse.class);

        return response;
    }
}
