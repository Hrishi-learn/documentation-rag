package com.rag.documentation_rag.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Array;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "document_chunks")
@Getter
public class DocumentChunk{

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    @Column(name = "id",nullable = false,updatable = false)
    private Long id;

    @Setter
    @Column(name = "content",nullable = false, columnDefinition = "TEXT")
    private String content;

    @Setter
    @Column(name = "document_id",updatable = false,nullable = false)
    private UUID documentId;

    @Setter
    @Column(name = "chunk_index",nullable = false)
    private int chunkIndex;

    @Setter
    @JdbcTypeCode(SqlTypes.VECTOR)
    @Array(length = 768)
    @Column(name = "embedding", nullable = false)
    private float[] embedding;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public DocumentChunk(String content,UUID documentId,int chunkIndex,float[] embedding){
        this.chunkIndex = chunkIndex;
        this.documentId=documentId;
        this.content=content;
        this.embedding=embedding;
    }

    protected DocumentChunk(){

    }

}
