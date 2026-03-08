package com.returngis.pulse.exception;

import java.math.BigDecimal;

public class InsufficientFundsException extends RuntimeException {

    private final Long accountId;
    private final BigDecimal requestedAmount;

    public InsufficientFundsException(Long accountId, BigDecimal requestedAmount) {
        super(String.format("Insufficient funds in account %d for amount: %s", accountId, requestedAmount));
        this.accountId = accountId;
        this.requestedAmount = requestedAmount;
    }

    public Long getAccountId() {
        return accountId;
    }

    public BigDecimal getRequestedAmount() {
        return requestedAmount;
    }
}
