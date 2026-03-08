package com.returngis.pulse.mapper;

import com.returngis.pulse.dto.TransactionDTO;
import com.returngis.pulse.model.Transaction;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {

    public TransactionDTO toDTO(Transaction transaction) {
        return new TransactionDTO(
                transaction.getId(),
                transaction.getFromAccount() != null ? transaction.getFromAccount().getId() : null,
                transaction.getFromAccount() != null ? transaction.getFromAccount().getAccountNumber() : null,
                transaction.getToAccount() != null ? transaction.getToAccount().getId() : null,
                transaction.getToAccount() != null ? transaction.getToAccount().getAccountNumber() : null,
                transaction.getAmount(),
                transaction.getDescription(),
                transaction.getTimestamp(),
                transaction.getType(),
                transaction.getStatus(),
                transaction.getReference());
    }
}
