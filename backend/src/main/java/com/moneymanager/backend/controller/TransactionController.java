package com.moneymanager.backend.controller;

import com.moneymanager.backend.dto.DailySummaryResponse;
import com.moneymanager.backend.dto.TransactionRequest;
import com.moneymanager.backend.dto.TransactionResponse;
import com.moneymanager.backend.service.TransactionService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public ResponseEntity<TransactionResponse> addTransaction(Authentication authentication, @RequestBody TransactionRequest request) {
        return ResponseEntity.ok(transactionService.addTransaction(authentication, request));
    }

    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getAll(Authentication authentication) {
        return ResponseEntity.ok(transactionService.getAllTransactions(authentication));
    }

    @GetMapping("/summary/daily")
    public ResponseEntity<DailySummaryResponse> getDailySummary(
            Authentication authentication,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(transactionService.getDailySummary(authentication, date));
    }
}
