package com.justinejeraldbaliguat.bankingsystemproject.controller;

import com.justinejeraldbaliguat.bankingsystemproject.dto.TransactionRequestDTO;
import com.justinejeraldbaliguat.bankingsystemproject.service.TransactionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
@RequestMapping("/api/transaction")
@Tag(name = "Transaction Controller", description = "Handles transactions operation")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("{id}")
    public ResponseEntity<?> createTransaction(@PathVariable Long id, @RequestBody TransactionRequestDTO transaction) {
        return switch (transaction.getType()) {
            case DEPOSIT ->
                    ResponseEntity.ok(transactionService.deposit(id, transaction.getAmount()));
            case WITHDRAW ->
                    ResponseEntity.ok(transactionService.withdraw(id, transaction.getAmount()));
            case TRANSFER ->
                    ResponseEntity.ok(transactionService.transfer(id, transaction.getToAccountNumber(), transaction.getAmount()));
            default -> ResponseEntity.ok().build();
        };

    }

    @GetMapping("{id}")
    public ResponseEntity<?> getTransactions(@PathVariable Long id) {
        return ResponseEntity.ok(transactionService.getTransactions(id));
    }
}
