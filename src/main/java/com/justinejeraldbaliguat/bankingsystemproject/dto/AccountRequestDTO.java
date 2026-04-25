package com.justinejeraldbaliguat.bankingsystemproject.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class AccountRequestDTO {
    @NotNull(message = "User Id is required")
    private String userId;

    @PositiveOrZero(message = "initial balance cannot be negative")
    private String initialBalance;
}
