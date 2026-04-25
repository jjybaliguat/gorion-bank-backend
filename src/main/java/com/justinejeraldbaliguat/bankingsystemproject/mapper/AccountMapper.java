package com.justinejeraldbaliguat.bankingsystemproject.mapper;

import com.justinejeraldbaliguat.bankingsystemproject.dto.AccountRequestDTO;
import com.justinejeraldbaliguat.bankingsystemproject.dto.AccountResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.dto.UserResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.model.Account;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {

    public static AccountResponseDTO toAccountDTO(Account account) {
        AccountResponseDTO dto = new AccountResponseDTO();
        dto.setId(account.getId());
        dto.setBalance(account.getBalance());
        dto.setStatus(account.getStatus());

        return dto;
    }
}
