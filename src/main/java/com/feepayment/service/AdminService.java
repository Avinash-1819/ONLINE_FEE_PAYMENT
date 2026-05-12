package com.feepayment.service;

import com.feepayment.model.FeeStructure;
import com.feepayment.repository.FeeStructureRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AdminService {

    private final FeeStructureRepository feeStructureRepository;

    public AdminService(FeeStructureRepository feeStructureRepository) {
        this.feeStructureRepository = feeStructureRepository;
    }

    public List<FeeStructure> listFees() {
        return feeStructureRepository.findAll();
    }

    public FeeStructure createFee(String category, Double amount, LocalDate dueDate) {
        FeeStructure fee = new FeeStructure(category, amount, dueDate);
        return feeStructureRepository.save(fee);
    }

    public Optional<FeeStructure> findById(String id) {
        return feeStructureRepository.findById(id);
    }

    public FeeStructure updateFee(String id, String category, Double amount, LocalDate dueDate) {
        FeeStructure fee = feeStructureRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Fee not found"));

        fee.setCategory(category);
        fee.setAmount(amount);
        fee.setDueDate(dueDate);
        return feeStructureRepository.save(fee);
    }

    public void deleteFee(String id) {
        feeStructureRepository.deleteById(id);
    }
}

