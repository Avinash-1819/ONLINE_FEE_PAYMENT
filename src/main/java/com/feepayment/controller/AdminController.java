package com.feepayment.controller;

import com.feepayment.model.FeeStructure;
import com.feepayment.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin/api/fees")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping
    public List<FeeStructure> listFees() {
        return adminService.listFees();
    }

    @PostMapping
    public ResponseEntity<?> createFee(@RequestBody FeeCreateRequest request) {
        if (request == null || request.category == null || request.category.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "category is required"));
        }
        if (request.amount == null || request.amount <= 0) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "amount must be > 0"));
        }
        FeeStructure saved = adminService.createFee(request.category, request.amount, request.dueDate);
        return ResponseEntity.ok(Map.of("success", true, "fee", saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateFee(@PathVariable String id, @RequestBody FeeUpdateRequest request) {
        FeeStructure updated = adminService.updateFee(id, request.category, request.amount, request.dueDate);
        return ResponseEntity.ok(Map.of("success", true, "fee", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteFee(@PathVariable String id) {
        adminService.deleteFee(id);
        return ResponseEntity.ok(Map.of("success", true));
    }

    public static class FeeCreateRequest {
        public String category;
        public Double amount;
        public LocalDate dueDate;
    }

    public static class FeeUpdateRequest {
        public String id;
        public String category;
        public Double amount;
        public LocalDate dueDate;
    }
}

