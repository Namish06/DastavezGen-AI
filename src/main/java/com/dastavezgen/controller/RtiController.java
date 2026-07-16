package com.dastavezgen.controller;

import com.dastavezgen.dto.request.RtiRequest;
import com.dastavezgen.dto.response.RtiResponse;
import com.dastavezgen.service.RtiService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/rti")
public class RtiController {

    private final RtiService rtiService;

    public RtiController(RtiService rtiService) {
        this.rtiService = rtiService;
    }

    @PostMapping("/generate")
    public RtiResponse generate(@Valid @RequestBody RtiRequest request) {

        return rtiService.generateRti(request);

    }
    @PostMapping("/pdf")
    public ResponseEntity<byte[]> generatePdf(
            @Valid @RequestBody RtiRequest request) throws IOException {

        byte[] pdf = rtiService.generateRtiPdf(request);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=rti-application.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}