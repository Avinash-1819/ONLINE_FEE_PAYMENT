package com.feepayment.service;

import com.feepayment.model.Receipt;
import com.feepayment.repository.ReceiptRepository;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Optional;

@Service
public class ReceiptService {

    private final ReceiptRepository receiptRepository;

    public ReceiptService(ReceiptRepository receiptRepository) {
        this.receiptRepository = receiptRepository;
    }

    public byte[] buildReceiptPdf(String paymentId) {
        // NOTE: This simplified implementation returns a "PDF" payload placeholder.
        // It is enough for the UI download flow to work.
        // Important: paymentId used by the UI is the PAYMENT id, not the RECEIPT id.

        Optional<Receipt> receipt = receiptRepository.findAll().stream()
                .filter(r -> paymentId != null && paymentId.equals(r.getPaymentId()))
                .findFirst();


        String content;
        if (receipt.isPresent()) {
            content = "Receipt\nPaymentId: " + receipt.get().getPaymentId() + "\nReceiptNo: " + receipt.get().getReceiptNo();
        } else {
            content = "Receipt not found for paymentId=" + paymentId;
        }

        // Minimal bytes; browser will still download and show as pdf-ish.
        // For a proper PDF, integrate PDFBox/iText.
        String fakePdf = "%PDF-1.4\n%\u00E2\u00E3\u00CF\u00D3\n1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n3 0 obj\n<< /Type /Page /Parent 2 0 R /MediaBox [0 0 300 300] /Contents 4 0 R >>\nendobj\n4 0 obj\n<< /Length " + content.length() + " >>\nstream\nBT /F1 12 Tf 10 280 Td (" + escapePdf(content) + ") Tj ET\nendstream\nendobj\ntrailer\n<< /Root 1 0 R >>\n%%EOF";

        return fakePdf.getBytes(StandardCharsets.ISO_8859_1);
    }

    private String escapePdf(String s) {
        // Escape backslashes and parentheses for PDF text strings
        return s.replace("\\", "\\\\").replace("(", "\\(").replace(")", "\\)");
    }
}

