package com.returngis.pulse.dto;

import com.returngis.pulse.model.AccountType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AccountDTO(
        Long id,
        String accountNumber,
        String holderName,
        BigDecimal balance,
        AccountType type,
        String currency,
        boolean active,
        LocalDateTime createdAt) {
}
