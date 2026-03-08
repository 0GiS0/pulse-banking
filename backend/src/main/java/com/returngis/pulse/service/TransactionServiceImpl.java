package com.returngis.pulse.service;

import com.returngis.pulse.dto.CreateTransferRequest;
import com.returngis.pulse.dto.PagedResponse;
import com.returngis.pulse.dto.TransactionDTO;
import com.returngis.pulse.exception.InsufficientFundsException;
import com.returngis.pulse.exception.ResourceNotFoundException;
import com.returngis.pulse.mapper.TransactionMapper;
import com.returngis.pulse.model.Account;
import com.returngis.pulse.model.Transaction;
import com.returngis.pulse.model.TransactionStatus;
import com.returngis.pulse.model.TransactionType;
import com.returngis.pulse.repository.AccountRepository;
import com.returngis.pulse.repository.TransactionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final TransactionMapper transactionMapper;

    public TransactionServiceImpl(TransactionRepository transactionRepository,
                                  AccountRepository accountRepository,
                                  TransactionMapper transactionMapper) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
        this.transactionMapper = transactionMapper;
    }

    @Override
    public PagedResponse<TransactionDTO> getAllTransactions(int page, int size) {
        Page<TransactionDTO> transactionPage = transactionRepository
                .findAll(PageRequest.of(page, size, Sort.by("timestamp").descending()))
                .map(transactionMapper::toDTO);
        return PagedResponse.of(transactionPage);
    }

    @Override
    public PagedResponse<TransactionDTO> getTransactionsByAccountId(Long accountId, int page, int size) {
        accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account", accountId.toString()));

        Page<TransactionDTO> transactionPage = transactionRepository
                .findByAccountId(accountId, PageRequest.of(page, size))
                .map(transactionMapper::toDTO);
        return PagedResponse.of(transactionPage);
    }

    @Override
    @Transactional
    public TransactionDTO createTransfer(CreateTransferRequest request) {
        if (request.fromAccountId().equals(request.toAccountId())) {
            throw new IllegalArgumentException("Source and destination accounts must be different");
        }

        Account fromAccount = accountRepository.findById(request.fromAccountId())
                .orElseThrow(() -> new ResourceNotFoundException("Account", request.fromAccountId().toString()));

        Account toAccount = accountRepository.findById(request.toAccountId())
                .orElseThrow(() -> new ResourceNotFoundException("Account", request.toAccountId().toString()));

        if (!fromAccount.isActive()) {
            throw new IllegalArgumentException("Source account is not active");
        }
        if (!toAccount.isActive()) {
            throw new IllegalArgumentException("Destination account is not active");
        }

        if (fromAccount.getBalance().compareTo(request.amount()) < 0) {
            throw new InsufficientFundsException(fromAccount.getId(), request.amount());
        }

        fromAccount.setBalance(fromAccount.getBalance().subtract(request.amount()));
        toAccount.setBalance(toAccount.getBalance().add(request.amount()));

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        Transaction transaction = new Transaction();
        transaction.setFromAccount(fromAccount);
        transaction.setToAccount(toAccount);
        transaction.setAmount(request.amount());
        transaction.setDescription(request.description());
        transaction.setType(TransactionType.TRANSFER);
        transaction.setStatus(TransactionStatus.COMPLETED);

        Transaction saved = transactionRepository.save(transaction);
        return transactionMapper.toDTO(saved);
    }
}
