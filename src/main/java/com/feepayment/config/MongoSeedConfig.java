package com.feepayment.config;

import com.feepayment.model.FeeStructure;
import com.feepayment.model.Payment;
import com.feepayment.model.Receipt;
import com.feepayment.model.User;
import com.feepayment.repository.FeeStructureRepository;
import com.feepayment.repository.PaymentRepository;
import com.feepayment.repository.ReceiptRepository;
import com.feepayment.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Configuration
public class MongoSeedConfig {

    @Bean
    public CommandLineRunner mongoSeed(
            UserRepository userRepository,
            FeeStructureRepository feeStructureRepository,
            PaymentRepository paymentRepository,
            ReceiptRepository receiptRepository
    ) {
        return args -> {
            if (userRepository.count() > 0) {
                return;
            }

            User admin = new User("Admin User", "admin@test.com", "admin123", "ADMIN");
            User student1 = new User("John Doe", "student1@test.com", "password", "STUDENT");
            User student2 = new User("Jane Smith", "student2@test.com", "password", "STUDENT");
            User staff = new User("Staff User", "staff@test.com", "password", "STAFF");

            userRepository.saveAll(List.of(admin, student1, student2, staff));

            // reload to get ids
            User savedAdmin = userRepository.findByEmail("admin@test.com").orElseThrow();
            User savedStudent1 = userRepository.findByEmail("student1@test.com").orElseThrow();

            FeeStructure fee1 = new FeeStructure("Tuition Fee", 1000.00, LocalDate.now().plusDays(10));
            FeeStructure fee2 = new FeeStructure("Lab Fee", 200.00, LocalDate.now().plusDays(10));
            feeStructureRepository.saveAll(List.of(fee1, fee2));

            Payment payment = new Payment(
                    savedStudent1.getId(),
                    1000.00,
                    Instant.now(),
                    "SUCCESS",
                    "REF-" + System.currentTimeMillis()
            );
            paymentRepository.save(payment);

            Receipt receipt = new Receipt(
                    payment.getId(),
                    "RCP-" + System.currentTimeMillis(),
                    Instant.now(),
                    ""
            );
            receiptRepository.save(receipt);
        };
    }
}

