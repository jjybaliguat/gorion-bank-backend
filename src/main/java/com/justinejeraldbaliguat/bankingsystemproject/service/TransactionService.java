package com.justinejeraldbaliguat.bankingsystemproject.service;

import com.justinejeraldbaliguat.bankingsystemproject.dto.TransactionResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.exceptions.AccountNotFoundException;
import com.justinejeraldbaliguat.bankingsystemproject.exceptions.InsuffiecientBalanceException;
import com.justinejeraldbaliguat.bankingsystemproject.mapper.TransactionMapper;
import com.justinejeraldbaliguat.bankingsystemproject.model.Account;
import com.justinejeraldbaliguat.bankingsystemproject.model.Transaction;
import com.justinejeraldbaliguat.bankingsystemproject.model.TransactionType;
import com.justinejeraldbaliguat.bankingsystemproject.repository.AccountRepository;
import com.justinejeraldbaliguat.bankingsystemproject.repository.TransactionRepository;
import com.justinejeraldbaliguat.bankingsystemproject.utils.ReferenceGenerator;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@Transactional
public class TransactionService {
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public TransactionService(AccountRepository accountRepository,  TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public TransactionResponseDTO deposit(Long userId, BigDecimal amount) {
        Account account = accountRepository.findByUser_Id(userId)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);
        Transaction transaction = transactionRepository.save(
                new Transaction(
                        TransactionType.Deposit,
                        amount,
                        ReferenceGenerator.generateReferenceNumber(),
                        "Successfully deposited " + amount,
                        account
                )
        );

        return TransactionMapper.toResponseDTO(transaction);
    }

    public TransactionResponseDTO withdraw(Long userId, BigDecimal amount) {
        Account account = accountRepository.findByUser_Id(userId)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        if(account.getBalance().subtract(amount).compareTo(BigDecimal.ZERO) < 0)
            throw new InsuffiecientBalanceException("Insufficient balance");
        account.setBalance(account.getBalance().subtract(amount));
        accountRepository.save(account);
        Transaction transaction = transactionRepository.save(
                new Transaction(
                        TransactionType.Withdraw,
                        amount,
                        ReferenceGenerator.generateReferenceNumber(),
                        "Successfully withdrawn " + amount,
                        account
                )
        );

        return TransactionMapper.toResponseDTO(transaction);
    }


    public void transfer(Long fromUserId, Long toUserId, BigDecimal amount) {}
}
