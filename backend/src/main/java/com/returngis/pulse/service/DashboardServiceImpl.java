package com.returngis.pulse.service;

import com.returngis.pulse.dto.DashboardSummaryDTO;
import com.returngis.pulse.dto.TransactionDTO;
import com.returngis.pulse.mapper.TransactionMapper;
import com.returngis.pulse.model.Account;
import com.returngis.pulse.repository.AccountRepository;
import com.returngis.pulse.repository.TransactionRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;

    public DashboardServiceImpl(AccountRepository accountRepository,
                                TransactionRepository transactionRepository,
                                TransactionMapper transactionMapper) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.transactionMapper = transactionMapper;
    }

    @Override
    public DashboardSummaryDTO getSummary() {
        List<Account> activeAccounts = accountRepository.findByActiveTrue();

        BigDecimal totalBalance = activeAccounts.stream()
                .map(Account::getBalance)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        int numberOfAccounts = activeAccounts.size();

        LocalDateTime thirtyDaysAgo = LocalDateTime.now().minusDays(30);

        BigDecimal monthlyIncome = activeAccounts.stream()
                .map(account -> transactionRepository.sumIncomeByAccountIdSince(account.getId(), thirtyDaysAgo))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal monthlyExpenses = activeAccounts.stream()
                .map(account -> transactionRepository.sumExpensesByAccountIdSince(account.getId(), thirtyDaysAgo))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        List<TransactionDTO> recentTransactions = transactionRepository
                .findAll(PageRequest.of(0, 5, Sort.by("timestamp").descending()))
                .map(transactionMapper::toDTO)
                .getContent();

        return new DashboardSummaryDTO(
                totalBalance,
                numberOfAccounts,
                monthlyIncome,
                monthlyExpenses,
                recentTransactions);
    }
}
