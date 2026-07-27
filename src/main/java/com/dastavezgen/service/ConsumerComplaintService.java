package com.dastavezgen.service;

import com.dastavezgen.dto.request.ComplaintRequest;
import com.dastavezgen.dto.response.ComplaintResponse;
import com.dastavezgen.entity.DocumentType;
import com.dastavezgen.pdf.PdfGeneratorService;
import com.dastavezgen.storage.FileStorageService;
import com.dastavezgen.template.ConsumerComplaintTemplateBuilder;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class ConsumerComplaintService {

    private final ConsumerComplaintTemplateBuilder templateBuilder;
    private final PdfGeneratorService pdfGeneratorService;
    private final FileStorageService fileStorageService;
    private final DocumentService documentService;

    public ConsumerComplaintService(
            ConsumerComplaintTemplateBuilder templateBuilder,
            PdfGeneratorService pdfGeneratorService,
            FileStorageService fileStorageService,
            DocumentService documentService) {

        this.templateBuilder = templateBuilder;
        this.pdfGeneratorService = pdfGeneratorService;
        this.fileStorageService = fileStorageService;
        this.documentService = documentService;
    }

    private String generateDocument(ComplaintRequest request) {
        return templateBuilder.build(request);
    }

    public ComplaintResponse generateComplaint(ComplaintRequest request) {

        return new ComplaintResponse(
                generateDocument(request)
        );
    }

    public byte[] generateComplaintPdf(ComplaintRequest request)
            throws IOException {

        String document = generateDocument(request);

        byte[] pdf = pdfGeneratorService.generatePdf(document);

        String filePath = fileStorageService.savePdf(pdf);

        documentService.saveDocument(
                "Consumer Complaint",
                DocumentType.CONSUMER_COMPLAINT,
                filePath
        );

        return pdf;
    }
}