package com.rag.documentation_rag.service;

import com.rag.documentation_rag.dto.DocumentResponse;
import org.apache.tika.Tika;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Service
public class DocumentIngestionService {

    private final Tika apacheTika = new Tika();

    public DocumentResponse fetchDetails(MultipartFile file){

        try {
            String text = apacheTika.parseToString(file.getInputStream());

            return new DocumentResponse(UUID.randomUUID().toString(),file.getName(),"PROCESSED",text.length());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
