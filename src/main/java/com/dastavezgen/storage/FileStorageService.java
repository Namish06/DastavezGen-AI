package com.dastavezgen.storage;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Service
public class FileStorageService {

    private static final String UPLOAD_DIR = "documents";

    public String savePdf(byte[] pdfBytes) throws IOException {

        Path uploadPath = Paths.get(UPLOAD_DIR);

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String fileName = UUID.randomUUID() + ".pdf";

        Path filePath = uploadPath.resolve(fileName);

        Files.write(filePath, pdfBytes);

        return filePath.toString();

    }
    public byte[] readFile(String filePath) throws IOException {

        return Files.readAllBytes(Paths.get(filePath));

    }
}