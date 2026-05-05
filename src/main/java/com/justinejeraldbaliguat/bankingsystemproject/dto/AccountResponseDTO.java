package com.justinejeraldbaliguat.bankingsystemproject.dto;

import com.justinejeraldbaliguat.bankingsystemproject.model.AccountStatus;

import java.math.BigDecimal;

public class AccountResponseDTO {
    private Long id;
    private AccountStatus status;
    private BigDecimal balance;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
