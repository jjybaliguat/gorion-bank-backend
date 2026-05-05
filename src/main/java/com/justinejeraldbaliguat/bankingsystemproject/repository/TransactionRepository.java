package com.justinejeraldbaliguat.bankingsystemproject.repository;

import com.justinejeraldbaliguat.bankingsystemproject.dto.TransactionResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByFromAccount_IdOrToAccount_IdOrderByCreatedAtDesc(Long fromAccountId, Long toAccountId);
}
