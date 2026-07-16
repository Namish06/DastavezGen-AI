package com.dastavezgen.service;

import com.dastavezgen.dto.request.RtiRequest;
import com.dastavezgen.dto.response.RtiResponse;
import com.dastavezgen.entity.DocumentType;
import com.dastavezgen.pdf.PdfGeneratorService;
import com.dastavezgen.storage.FileStorageService;
import com.dastavezgen.template.RtiTemplateBuilder;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class RtiService {

    private final RtiTemplateBuilder templateBuilder;
    private final PdfGeneratorService pdfGeneratorService;
    private final FileStorageService fileStorageService;
    private final DocumentService documentService;
    public RtiService(
            RtiTemplateBuilder templateBuilder,
            PdfGeneratorService pdfGeneratorService,
            FileStorageService fileStorageService,
            DocumentService documentService) {

        this.templateBuilder = templateBuilder;
        this.pdfGeneratorService = pdfGeneratorService;
        this.fileStorageService = fileStorageService;
        this.documentService = documentService;
    }

    private String generateDocument(RtiRequest request) {
        return templateBuilder.build(request);
    }

    public RtiResponse generateRti(RtiRequest request) {

        return new RtiResponse(generateDocument(request));

    }

    public byte[] generateRtiPdf(RtiRequest request) throws IOException {

        String document = generateDocument(request);

        byte[] pdf = pdfGeneratorService.generatePdf(document);

        String filePath = fileStorageService.savePdf(pdf);

        documentService.saveDocument(
                "RTI Application",
                DocumentType.RTI,
                filePath
        );

        return pdf;
    }

    }
