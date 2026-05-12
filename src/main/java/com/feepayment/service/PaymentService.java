package com.feepayment.service;

import com.feepayment.model.FeeStructure;
import com.feepayment.model.Payment;
import com.feepayment.model.Receipt;
import com.feepayment.repository.FeeStructureRepository;
import com.feepayment.repository.PaymentRepository;
import com.feepayment.repository.ReceiptRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;

@Service
public class PaymentService {

    private final FeeStructureRepository feeStructureRepository;
    private final PaymentRepository paymentRepository;
    private final ReceiptRepository receiptRepository;

    public PaymentService(FeeStructureRepository feeStructureRepository,
                           PaymentRepository paymentRepository,
                           ReceiptRepository receiptRepository) {
        this.feeStructureRepository = feeStructureRepository;
        this.paymentRepository = paymentRepository;
        this.receiptRepository = receiptRepository;
    }

    public PaymentResult completePayment(String category, Double amount) {
        FeeStructure fee = feeStructureRepository.findByCategory(category)
                .orElseThrow(() -> new IllegalStateException("Unknown fee category: " + category));

        if (fee.getAmount() != null && Double.compare(fee.getAmount(), amount) != 0) {
            // allow small rounding differences
            double diff = Math.abs(fee.getAmount() - amount);
            if (diff > 0.01) {
                throw new IllegalStateException("Amount mismatch for category. Expected " + fee.getAmount() + " got " + amount);
            }
        }

        // For this simplified version: choose the first student in DB as payer
        // (existing UI doesn't provide logged-in student id)
        String userId = feeStructureRepository.findAnyStudentUserIdFallback();

        String referenceNo = "REF-" + System.currentTimeMillis();
        Payment payment = new Payment(userId, amount, Instant.now(), "COMPLETED", referenceNo);
        paymentRepository.save(payment);

        Receipt receipt = new Receipt(payment.getId(), "RCP-" + System.currentTimeMillis(), Instant.now(), "");
        receiptRepository.save(receipt);

        return new PaymentResult(payment.getId(), referenceNo, "COMPLETED");
    }

    public record PaymentResult(String paymentId, String referenceNo, String status) {}
}

