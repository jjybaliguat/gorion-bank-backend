package com.justinejeraldbaliguat.bankingsystemproject.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TransactionType type;

    @Column(nullable = false)
    private String description;

    @Column(nullable = true, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(unique = true, nullable = false)
    private String referenceNumber;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "from_account_id")
    private Account fromAccount;

    @ManyToOne
    @JoinColumn(name = "to_account_id")
    private Account toAccount;

    public Transaction() {
        super();
    }

    public Transaction(TransactionType type, BigDecimal amount, String referenceNumber, String description, Account  fromAccount) {
        setType(type);
        setAmount(amount);
        setReferenceNumber(referenceNumber);
        setDescription(description);
        setFromAccount(fromAccount);
    }

    public Transaction(TransactionType type, BigDecimal amount, String referenceNumber, String description, Account  fromAccount, Account toAccount) {
        setType(type);
        setAmount(amount);
        setReferenceNumber(referenceNumber);
        setDescription(description);
        setFromAccount(fromAccount);
        setToAccount(toAccount);
    }


    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
