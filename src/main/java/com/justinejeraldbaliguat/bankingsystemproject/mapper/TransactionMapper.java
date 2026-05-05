package com.justinejeraldbaliguat.bankingsystemproject.mapper;

import com.justinejeraldbaliguat.bankingsystemproject.dto.TransactionResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.model.Transaction;
import com.justinejeraldbaliguat.bankingsystemproject.model.TransactionType;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {

    public static TransactionResponseDTO toResponseDTO(Transaction tx, Long currentAccountId) {
        TransactionResponseDTO res = new TransactionResponseDTO();

        res.setId(tx.getId());
        res.setType(tx.getType());
        res.setAmount(tx.getAmount());
        res.setReferenceNumber(tx.getReferenceNumber());
        res.setCreatedAt(tx.getCreatedAt());

        res.setFromAccountId(
                tx.getFromAccount() != null ? tx.getFromAccount().getId() : null
        );

        res.setToAccountId(
                tx.getToAccount() != null ? tx.getToAccount().getId() : null
        );

        String description;
        if (tx.getType() == TransactionType.TRANSFER) {
            if (tx.getToAccount() != null &&
                    tx.getToAccount().getId().equals(currentAccountId)) {

                description = "Received ₱" + tx.getAmount() +
                        " from " + tx.getFromAccount().getUser().getPhoneNumber();

            } else {

                description = "Sent ₱" + tx.getAmount() +
                        " to " + tx.getToAccount().getUser().getPhoneNumber();
            }
        } else {
            description = tx.getDescription();
        }


        res.setDescription(description);

        // 🔥 important for UI
        if (tx.getToAccount() != null && tx.getToAccount().getId().equals(currentAccountId)) {
            res.setDirection("INCOMING");
        } else {
            res.setDirection("OUTGOING");
        }
        return res;
    }
}
