package com.rag.documentation_rag.service;

import com.rag.documentation_rag.DocumentStatus;
import com.rag.documentation_rag.dto.DocumentResponse;
import com.rag.documentation_rag.dto.OllamaEmbeddingResponse;
import com.rag.documentation_rag.entity.Document;
import com.rag.documentation_rag.entity.DocumentChunk;
import lombok.RequiredArgsConstructor;
import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DocumentIngestionService {

    private final Tika apacheTika = new Tika();
    private final OllamaEmbeddingService ollamaEmbeddingService;
    private final ChunkingService chunkingService;
    private final DocumentPersistenceService documentPersistenceService;
    /*
    * Steps:
    * 1. Parsing pdf
    * 2. chunking
    * 3. embedding
    * 4. Insert to DB.
    * */

    public DocumentResponse ingest(MultipartFile file){
        String text;
        try {
            text = apacheTika.parseToString(file.getInputStream());
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
        List<String> chunks = chunkingService.getChunks(text);
        OllamaEmbeddingResponse response = ollamaEmbeddingService.embeddingService(chunks);

        Document document = new Document(file.getOriginalFilename(), DocumentStatus.PROCESSED);

        try {
            document = documentPersistenceService.persistDocumentAndChunk(document,response,chunks);
        } catch (RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }

        return new DocumentResponse(document.getId().toString(),file.getOriginalFilename(),DocumentStatus.PROCESSED.toString(),text.length());
    }


}
