package com.feepayment.controller;

import com.feepayment.service.PaymentService;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/student/api/payment")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/complete")
    public ResponseEntity<?> completePayment(@RequestBody CompletePaymentRequest request) {
        if (request == null || request.getCategory() == null || request.getCategory().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "category is required"));
        }
        if (request.getAmount() == null || request.getAmount() <= 0) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "amount must be > 0"));
        }

        try {
            PaymentService.PaymentResult result = paymentService.completePayment(request.getCategory(), request.getAmount());
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "paymentId", result.paymentId(),
                    "referenceNo", result.referenceNo(),
                    "status", result.status()
            ));
        } catch (IllegalStateException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("success", false, "message", ex.getMessage()));
        }
    }

    public static class CompletePaymentRequest {
        @NotNull
        private String category;
        @NotNull
        private Double amount;

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public Double getAmount() {
            return amount;
        }

        public void setAmount(Double amount) {
            this.amount = amount;
        }
    }
}


