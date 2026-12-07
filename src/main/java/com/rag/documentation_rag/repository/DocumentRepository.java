package com.rag.documentation_rag.repository;

import com.rag.documentation_rag.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DocumentRepository extends JpaRepository<Document, UUID>{

}
