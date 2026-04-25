package com.justinejeraldbaliguat.bankingsystemproject.dto;

import com.justinejeraldbaliguat.bankingsystemproject.model.AccountStatus;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class AccountResponseDTO {
    private Long id;
    private AccountStatus status;
    private BigDecimal balance;
}
