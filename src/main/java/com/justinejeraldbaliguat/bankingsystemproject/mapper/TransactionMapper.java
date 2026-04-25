package com.justinejeraldbaliguat.bankingsystemproject.mapper;

import com.justinejeraldbaliguat.bankingsystemproject.dto.TransactionResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.model.Transaction;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {

    public static TransactionResponseDTO toResponseDTO(Transaction transaction) {
        TransactionResponseDTO dto = new TransactionResponseDTO();

        dto.setReferenceNumber(transaction.getReferenceNumber());
        dto.setAmount(transaction.getAmount());
        dto.setType(transaction.getType());
        dto.setCreatedAt(transaction.getCreatedAt());

        return dto;
    }
}
