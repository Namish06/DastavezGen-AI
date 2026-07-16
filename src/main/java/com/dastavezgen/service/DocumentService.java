package com.dastavezgen.service;

import com.dastavezgen.dto.response.DocumentResponse;
import com.dastavezgen.entity.DocumentType;
import com.dastavezgen.entity.GeneratedDocument;
import com.dastavezgen.repository.GeneratedDocumentRepository;
import com.dastavezgen.storage.FileStorageService;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DocumentService {

    private final GeneratedDocumentRepository repository;
    private final FileStorageService fileStorageService;
    public DocumentService(
            GeneratedDocumentRepository repository,
            FileStorageService fileStorageService) {

        this.repository = repository;
        this.fileStorageService = fileStorageService;
    }

    public GeneratedDocument saveDocument(String title,
                                          DocumentType type,
                                          String filePath) {

        GeneratedDocument document = new GeneratedDocument();

        document.setTitle(title);

        document.setDocumentType(type);

        document.setGeneratedAt(LocalDateTime.now());

        document.setFilePath(filePath);

        return repository.save(document);
    }
    public List<DocumentResponse> getAllDocuments() {

        return repository.findAll()
                .stream()
                .map(document -> new DocumentResponse(
                        document.getId(),
                        document.getTitle(),
                        document.getDocumentType(),
                        document.getGeneratedAt()
                ))
                .toList();

    }
    public GeneratedDocument getDocument(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Document not found"));

    }
    public byte[] downloadDocument(Long id) throws IOException {

        GeneratedDocument document = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Document not found"));

        return fileStorageService.readFile(document.getFilePath());

    }

}