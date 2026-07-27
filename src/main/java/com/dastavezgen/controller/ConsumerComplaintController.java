package com.dastavezgen.controller;

import com.dastavezgen.dto.request.ComplaintRequest;
import com.dastavezgen.dto.response.ComplaintResponse;
import com.dastavezgen.service.ConsumerComplaintService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/complaints")
public class ConsumerComplaintController {

    private final ConsumerComplaintService complaintService;

    public ConsumerComplaintController(
            ConsumerComplaintService complaintService) {

        this.complaintService = complaintService;
    }

    @PostMapping
    public ComplaintResponse generateComplaint(
            @Valid @RequestBody ComplaintRequest request) {

        return complaintService.generateComplaint(request);
    }

    @PostMapping("/pdf")
    public ResponseEntity<byte[]> generateComplaintPdf(
            @Valid @RequestBody ComplaintRequest request)
            throws IOException {

        byte[] pdf = complaintService.generateComplaintPdf(request);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=consumer-complaint.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}