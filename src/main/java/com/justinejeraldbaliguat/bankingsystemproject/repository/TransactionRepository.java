package com.justinejeraldbaliguat.bankingsystemproject.repository;

import com.justinejeraldbaliguat.bankingsystemproject.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
