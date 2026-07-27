package com.dastavezgen.service;
import com.dastavezgen.entity.User;
import com.dastavezgen.dto.response.DocumentResponse;
import com.dastavezgen.entity.DocumentType;
import com.dastavezgen.entity.GeneratedDocument;
import com.dastavezgen.exception.DocumentAccessDeniedException;
import com.dastavezgen.exception.DocumentNotFoundException;
import com.dastavezgen.repository.GeneratedDocumentRepository;
import com.dastavezgen.storage.FileStorageService;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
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

    public GeneratedDocument saveDocument(
            String title,
            DocumentType type,
            String filePath) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User currentUser = (User) authentication.getPrincipal();

        GeneratedDocument document = new GeneratedDocument();

        document.setTitle(title);
        document.setDocumentType(type);
        document.setGeneratedAt(LocalDateTime.now());
        document.setFilePath(filePath);
        document.setUser(currentUser);

        return repository.save(document);
    }
    public List<DocumentResponse> getAllDocuments() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User currentUser = (User) authentication.getPrincipal();

        return repository.findByUser(currentUser)
                .stream()
                .map(document -> new DocumentResponse(
                        document.getId(),
                        document.getTitle(),
                        document.getDocumentType(),
                        document.getGeneratedAt()
                ))
                .toList();
    }
    public DocumentResponse getDocument(Long id) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User currentUser = (User) authentication.getPrincipal();

        GeneratedDocument document = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Document not found"));

        if (!document.getUser().getId().equals(currentUser.getId())) {
            throw new RuntimeException("Access Denied");
        }

        return new DocumentResponse(
                document.getId(),
                document.getTitle(),
                document.getDocumentType(),
                document.getGeneratedAt()
        );
    }
    public byte[] downloadDocument(Long id) throws IOException {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User currentUser = (User) authentication.getPrincipal();

        GeneratedDocument document = repository.findById(id)
                .orElseThrow(() ->
                        new DocumentNotFoundException("Document not found"));

        if (!document.getUser().getId().equals(currentUser.getId())) {
            throw new DocumentAccessDeniedException("Access Denied");
        }

        return fileStorageService.readFile(document.getFilePath());

    }

}