package com.dastavezgen.service;

import com.dastavezgen.dto.request.TenantNoticeRequest;
import com.dastavezgen.dto.response.TenantNoticeResponse;
import com.dastavezgen.entity.DocumentType;
import com.dastavezgen.pdf.PdfGeneratorService;
import com.dastavezgen.storage.FileStorageService;
import com.dastavezgen.template.TenantNoticeTemplateBuilder;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class TenantNoticeService {

    private final TenantNoticeTemplateBuilder templateBuilder;
    private final PdfGeneratorService pdfGeneratorService;
    private final FileStorageService fileStorageService;
    private final DocumentService documentService;

    public TenantNoticeService(
            TenantNoticeTemplateBuilder templateBuilder,
            PdfGeneratorService pdfGeneratorService,
            FileStorageService fileStorageService,
            DocumentService documentService) {

        this.templateBuilder = templateBuilder;
        this.pdfGeneratorService = pdfGeneratorService;
        this.fileStorageService = fileStorageService;
        this.documentService = documentService;
    }

    private String generateDocument(TenantNoticeRequest request) {
        return templateBuilder.build(request);
    }

    public TenantNoticeResponse generateNotice(TenantNoticeRequest request) {

        return new TenantNoticeResponse(
                generateDocument(request)
        );
    }

    public byte[] generateNoticePdf(TenantNoticeRequest request)
            throws IOException {

        String document = generateDocument(request);

        byte[] pdf = pdfGeneratorService.generatePdf(document);

        String filePath = fileStorageService.savePdf(pdf);

        documentService.saveDocument(
                "Tenant Security Deposit Notice",
                DocumentType.TENANT_NOTICE,
                filePath
        );

        return pdf;
    }
}