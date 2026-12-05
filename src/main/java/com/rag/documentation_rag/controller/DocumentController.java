package com.rag.documentation_rag.controller;

import com.rag.documentation_rag.dto.DocumentResponse;
import com.rag.documentation_rag.service.DocumentIngestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/document")
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentIngestionService documentIngestionService;

    @PostMapping(value = "/upload",
    consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<DocumentResponse> upload(@RequestParam("file")MultipartFile file){
        DocumentResponse documentResponse = documentIngestionService.fetchDetails(file);

        return ResponseEntity.ok(documentResponse);
    }
}
