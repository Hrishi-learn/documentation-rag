package com.rag.documentation_rag.entity;

import com.rag.documentation_rag.DocumentStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "documents")
@Getter
public class Document{

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id",updatable = false,nullable = false)
    private UUID id;

    @Setter
    @Column(name = "filename", nullable = false)
    private String filename;

    @Setter
    @Enumerated(EnumType.STRING)
    @Column(name = "status",nullable = false, length = 30)
    private DocumentStatus status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public Document(String filename, DocumentStatus status){
        this.filename = filename;
        this.status = status;
    }
    protected Document(){

    }

}
