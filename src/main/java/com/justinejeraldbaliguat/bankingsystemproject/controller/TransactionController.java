package com.justinejeraldbaliguat.bankingsystemproject.controller;

import com.justinejeraldbaliguat.bankingsystemproject.dto.TransactionRequestDTO;
import com.justinejeraldbaliguat.bankingsystemproject.service.TransactionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/transaction")
@Tag(name = "Transaction Controller", description = "Handles transactions operation")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping()
    public ResponseEntity<?> createTransaction(@RequestBody TransactionRequestDTO transaction) {
        return switch (transaction.getType()) {
            case Deposit ->
                    ResponseEntity.ok(transactionService.deposit(transaction.getFromAccountId(), transaction.getAmount()));
            case Withdraw ->
                    ResponseEntity.ok(transactionService.withdraw(transaction.getFromAccountId(), transaction.getAmount()));
            default -> ResponseEntity.ok().build();
        };

    }
}
