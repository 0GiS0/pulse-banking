package com.returngis.pulse.dto;

import com.returngis.pulse.model.TransactionStatus;
import com.returngis.pulse.model.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionDTO(
        Long id,
        Long fromAccountId,
        String fromAccountNumber,
        Long toAccountId,
        String toAccountNumber,
        BigDecimal amount,
        String description,
        LocalDateTime timestamp,
        TransactionType type,
        TransactionStatus status,
        String reference) {
}
