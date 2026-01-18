package com.fintech.loan.consumer.controller;

import com.fintech.loan.consumer.dto.LoanResponseDto;
import com.fintech.loan.consumer.service.LoanConsumerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/consumer/loans")
public class LoanConsumerController {

    private final LoanConsumerService loanConsumerService;

    public LoanConsumerController(LoanConsumerService loanConsumerService) {
        this.loanConsumerService = loanConsumerService;
    }

    // GET all loans via provider service
    @GetMapping
    public ResponseEntity<List<LoanResponseDto>> getAllLoans(
            @RequestHeader("Authorization") String token) {

        List<LoanResponseDto> loans = loanConsumerService.getAllLoans(token);
        return ResponseEntity.ok(loans);
    }

    // GET loan by ID via provider service
    @GetMapping("/{id}")
    public ResponseEntity<LoanResponseDto> getLoanById(
            @PathVariable Long id,
            @RequestHeader("Authorization") String token) {

        LoanResponseDto loan = loanConsumerService.getLoanById(id, token);
        return ResponseEntity.ok(loan);
    }
}
