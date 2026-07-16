package com.dastavezgen.dto.response;

import com.dastavezgen.entity.DocumentType;

import java.time.LocalDateTime;

public class DocumentResponse {

    private Long id;

    private String title;

    private DocumentType documentType;

    private LocalDateTime generatedAt;

    public DocumentResponse() {
    }

    public DocumentResponse(Long id,
                            String title,
                            DocumentType documentType,
                            LocalDateTime generatedAt) {

        this.id = id;
        this.title = title;
        this.documentType = documentType;
        this.generatedAt = generatedAt;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public DocumentType getDocumentType() {
        return documentType;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDocumentType(DocumentType documentType) {
        this.documentType = documentType;
    }

    public void setGeneratedAt(LocalDateTime generatedAt) {
        this.generatedAt = generatedAt;
    }
}