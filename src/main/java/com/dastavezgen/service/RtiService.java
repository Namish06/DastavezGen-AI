package com.dastavezgen.service;

import com.dastavezgen.dto.request.RtiRequest;
import com.dastavezgen.dto.response.RtiResponse;
import com.dastavezgen.pdf.PdfGeneratorService;
import com.dastavezgen.template.RtiTemplateBuilder;
import org.springframework.stereotype.Service;

@Service
public class RtiService {

    private final RtiTemplateBuilder templateBuilder;
    private final PdfGeneratorService pdfGeneratorService;

    public RtiService(
            RtiTemplateBuilder templateBuilder,
            PdfGeneratorService pdfGeneratorService) {

        this.templateBuilder = templateBuilder;
        this.pdfGeneratorService = pdfGeneratorService;
    }

    public RtiResponse generateRti(RtiRequest request) {

        String document = templateBuilder.build(request);

        return new RtiResponse(document);
    }
    public byte[] generateRtiPdf(RtiRequest request){

        String document = templateBuilder.build(request);

        return pdfGeneratorService.generatePdf(document);

    }
}