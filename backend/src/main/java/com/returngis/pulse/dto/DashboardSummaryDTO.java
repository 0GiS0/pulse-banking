package com.returngis.pulse.dto;

import java.math.BigDecimal;
import java.util.List;

public record DashboardSummaryDTO(
        BigDecimal totalBalance,
        int numberOfAccounts,
        BigDecimal monthlyIncome,
        BigDecimal monthlyExpenses,
        List<TransactionDTO> recentTransactions) {
}
