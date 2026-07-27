package com.dastavezgen.repository;

import com.dastavezgen.entity.GeneratedDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import com.dastavezgen.entity.User;

import java.util.List;

public interface GeneratedDocumentRepository
        extends JpaRepository<GeneratedDocument, Long> {
    List<GeneratedDocument> findByUser(User user);
}