package com.dastavezgen.controller;

import com.dastavezgen.dto.request.TenantNoticeRequest;
import com.dastavezgen.dto.response.TenantNoticeResponse;
import com.dastavezgen.service.TenantNoticeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/tenant-notices")
public class TenantNoticeController {

    private final TenantNoticeService tenantNoticeService;

    public TenantNoticeController(
            TenantNoticeService tenantNoticeService) {

        this.tenantNoticeService = tenantNoticeService;
    }

    @PostMapping
    public TenantNoticeResponse generateNotice(
            @Valid @RequestBody TenantNoticeRequest request) {

        return tenantNoticeService.generateNotice(request);
    }

    @PostMapping("/pdf")
    public ResponseEntity<byte[]> generateNoticePdf(
            @Valid @RequestBody TenantNoticeRequest request)
            throws IOException {

        byte[] pdf = tenantNoticeService.generateNoticePdf(request);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=tenant-notice.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}