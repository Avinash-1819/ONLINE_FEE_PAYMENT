package com.feepayment.controller;

import com.feepayment.service.ReceiptService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class ReceiptController {

    private final ReceiptService receiptService;

    public ReceiptController(ReceiptService receiptService) {
        this.receiptService = receiptService;
    }

    @GetMapping({"/api/receipts/{paymentId}/download", "/api/receipts/download/{paymentId}"})
    public ResponseEntity<byte[]> downloadReceipt(@PathVariable String paymentId) {
        var receiptPdf = receiptService.buildReceiptPdf(paymentId);

        String fileName = "receipt_" + paymentId + ".pdf";

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(receiptPdf);
    }
}

