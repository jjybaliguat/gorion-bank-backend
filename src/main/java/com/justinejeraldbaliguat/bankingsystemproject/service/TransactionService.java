package com.justinejeraldbaliguat.bankingsystemproject.service;

import com.justinejeraldbaliguat.bankingsystemproject.dto.TransactionResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.exceptions.AccountNotFoundException;
import com.justinejeraldbaliguat.bankingsystemproject.exceptions.InsuffiecientBalanceException;
import com.justinejeraldbaliguat.bankingsystemproject.mapper.TransactionMapper;
import com.justinejeraldbaliguat.bankingsystemproject.model.Account;
import com.justinejeraldbaliguat.bankingsystemproject.model.Transaction;
import com.justinejeraldbaliguat.bankingsystemproject.model.TransactionType;
import com.justinejeraldbaliguat.bankingsystemproject.model.User;
import com.justinejeraldbaliguat.bankingsystemproject.repository.AccountRepository;
import com.justinejeraldbaliguat.bankingsystemproject.repository.TransactionRepository;
import com.justinejeraldbaliguat.bankingsystemproject.repository.UserRepository;
import com.justinejeraldbaliguat.bankingsystemproject.utils.ReferenceGenerator;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class TransactionService {
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    public TransactionService(AccountRepository accountRepository,  TransactionRepository transactionRepository, UserRepository userRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public TransactionResponseDTO deposit(Long userId, BigDecimal amount) {
        Account account = accountRepository.findByUser_Id(userId)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);
        Transaction transaction = transactionRepository.save(
                new Transaction(
                        TransactionType.DEPOSIT,
                        amount,
                        ReferenceGenerator.generateReferenceNumber(),
                        "Successfully deposited ₱" + amount,
                        account,
                        account
                )
        );

        return TransactionMapper.toResponseDTO(transaction, userId);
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
                        TransactionType.WITHDRAW,
                        amount,
                        ReferenceGenerator.generateReferenceNumber(),
                        "Successfully withdrawn ₱" + amount,
                        account
                )
        );

        return TransactionMapper.toResponseDTO(transaction, userId);
    }


    @Transactional
    public TransactionResponseDTO transfer(Long fromUserId, String toAccountNumber, BigDecimal amount) {
        Account fromAccount = accountRepository.findByUser_Id(fromUserId)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));
        User toUser = userRepository.findByPhoneNumber(toAccountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));
        Account toAccount = toUser.getAccounts().getFirst();

        if(fromAccount.getBalance().subtract(amount).compareTo(BigDecimal.ZERO) < 0){
            throw new InsuffiecientBalanceException("Insufficient balance");
        }

        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
        toAccount.setBalance(toAccount.getBalance().add(amount));

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        Transaction transaction = transactionRepository.save(
                new Transaction(
                        TransactionType.TRANSFER,
                        amount,
                        ReferenceGenerator.generateReferenceNumber(),
                        "Transfered beween accounts",
                        fromAccount,
                        toAccount
                )
        );

        return TransactionMapper.toResponseDTO(transactionRepository.save(transaction), fromUserId);
    }

    public List<TransactionResponseDTO>  getTransactions(Long accountId) {
       List<Transaction> transactions = transactionRepository.findByFromAccount_IdOrToAccount_IdOrderByCreatedAtDesc(accountId, accountId);

       return transactions.stream()
               .map(tx -> TransactionMapper.toResponseDTO(tx, accountId))
               .toList();
    }
}
