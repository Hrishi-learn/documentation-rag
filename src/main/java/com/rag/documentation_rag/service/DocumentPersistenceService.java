package com.rag.documentation_rag.service;

import com.rag.documentation_rag.dto.OllamaEmbeddingResponse;
import com.rag.documentation_rag.entity.Document;
import com.rag.documentation_rag.entity.DocumentChunk;
import com.rag.documentation_rag.repository.DocumentChunkRepository;
import com.rag.documentation_rag.repository.DocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DocumentPersistenceService {

    private final DocumentRepository documentRepository;
    private final DocumentChunkRepository documentChunkRepository;

    @Transactional
    public Document persistDocumentAndChunk(Document document, OllamaEmbeddingResponse response, List<String> chunks){

        Document savedDocument = documentRepository.save(document);
        List<DocumentChunk> documentChunks = new ArrayList<>();
        for(int i = 0;i<chunks.size();i++){
            float [] embedding  = toFloatArray(response.getEmbeddings().get(i));
            DocumentChunk documentChunk = new DocumentChunk(chunks.get(i),savedDocument.getId(),i,embedding);
            documentChunks.add(documentChunk);
        }
        documentChunkRepository.saveAll(documentChunks);

        return savedDocument;
    }

    private float[] toFloatArray(List<Double> doubles) {
        float[] result = new float[doubles.size()];
        for (int i = 0; i < doubles.size(); i++) {
            result[i] = doubles.get(i).floatValue();
        }
        return result;
    }
}
