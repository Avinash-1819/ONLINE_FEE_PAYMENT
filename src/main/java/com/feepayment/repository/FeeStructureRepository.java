package com.feepayment.repository;

import com.feepayment.model.FeeStructure;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface FeeStructureRepository extends MongoRepository<FeeStructure, String> {

    Optional<FeeStructure> findByCategory(String category);


    // Minimal helper used by PaymentService (until auth is implemented)
    default String findAnyStudentUserIdFallback() {
        return "STUDENT"; // placeholder
    }
}



