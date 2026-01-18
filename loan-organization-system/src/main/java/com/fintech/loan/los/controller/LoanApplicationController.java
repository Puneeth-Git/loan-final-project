package com.fintech.loan.los.controller;

import com.fintech.loan.los.dto.LoanApplicationRequestDto;
import com.fintech.loan.los.entity.LoanApplication;
import com.fintech.loan.los.service.LoanApplicationService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@RestController
@RequestMapping("/api/loans")
public class LoanApplicationController {

    @Autowired
    private LoanApplicationService service;

    private static final Logger logger = LogManager.getLogger(LoanApplicationController.class);

    // CREATE Loan
    @PostMapping(consumes = "application/json", produces = "application/json")
    public ResponseEntity<LoanApplication> applyLoan(@Valid @RequestBody LoanApplicationRequestDto dto) {
        logger.info("Received request to apply for loan: {}", dto);
        LoanApplication loan = service.applyLoan(dto);
        logger.info("Loan created successfully with ID: {}", loan.getId());
        return new ResponseEntity<>(loan, HttpStatus.CREATED);
    }

    // GET ALL Loans
    @GetMapping
    public ResponseEntity<List<LoanApplication>> getAllLoans() {
        logger.info("Received request to fetch all loans");
        List<LoanApplication> loans = service.getAllLoans();
        logger.info("Returning {} loans", loans.size());
        return ResponseEntity.ok(loans);
    }

    // GET Loan by ID
    @GetMapping("/{id}")
    public ResponseEntity<LoanApplication> getLoanById(@PathVariable Long id) {
        logger.info("Received request to fetch loan with ID: {}", id);
        LoanApplication loan = service.getLoanById(id);
        logger.info("Returning loan: {}", loan);
        return ResponseEntity.ok(loan);
    }

    // UPDATE Loan Status
    @PutMapping("/{id}/status")
    public ResponseEntity<LoanApplication> updateStatus(@PathVariable Long id, @RequestParam String status) {
        logger.info("Received request to update status of loan ID {} to '{}'", id, status);
        LoanApplication updatedLoan = service.updateLoanStatus(id, status);
        logger.info("Loan ID {} status updated to '{}'", id, status);
        return ResponseEntity.ok(updatedLoan);
    }

    // DELETE Loan
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLoan(@PathVariable Long id) {
        logger.info("Received request to delete loan with ID: {}", id);
        service.deleteLoan(id);
        logger.info("Loan ID {} deleted successfully", id);
        return ResponseEntity.noContent().build();
    }
}
