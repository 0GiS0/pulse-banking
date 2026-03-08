package com.returngis.pulse.service;

import com.returngis.pulse.dto.AccountDTO;
import com.returngis.pulse.dto.CreateAccountRequest;
import com.returngis.pulse.dto.PagedResponse;
import com.returngis.pulse.exception.ResourceNotFoundException;
import com.returngis.pulse.mapper.AccountMapper;
import com.returngis.pulse.model.Account;
import com.returngis.pulse.model.AccountType;
import com.returngis.pulse.repository.AccountRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;

    public AccountServiceImpl(AccountRepository accountRepository, AccountMapper accountMapper) {
        this.accountRepository = accountRepository;
        this.accountMapper = accountMapper;
    }

    @Override
    public PagedResponse<AccountDTO> getAllAccounts(int page, int size) {
        Page<AccountDTO> accountPage = accountRepository
                .findAll(PageRequest.of(page, size, Sort.by("holderName").ascending()))
                .map(accountMapper::toDTO);
        return PagedResponse.of(accountPage);
    }

    @Override
    public List<AccountDTO> getActiveAccounts() {
        return accountRepository.findByActiveTrue().stream()
                .map(accountMapper::toDTO)
                .toList();
    }

    @Override
    public AccountDTO getAccountById(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account", id.toString()));
        return accountMapper.toDTO(account);
    }

    @Override
    @Transactional
    public AccountDTO createAccount(CreateAccountRequest request) {
        Account account = accountMapper.toEntity(request);
        Account saved = accountRepository.save(account);
        return accountMapper.toDTO(saved);
    }

    @Override
    @Transactional
    public AccountDTO updateAccount(Long id, CreateAccountRequest request) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account", id.toString()));

        account.setHolderName(request.holderName());
        account.setType(request.type() != null ? request.type() : AccountType.CHECKING);
        account.setCurrency(request.currency() != null ? request.currency() : "EUR");

        Account updated = accountRepository.save(account);
        return accountMapper.toDTO(updated);
    }

    @Override
    @Transactional
    public void deleteAccount(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account", id.toString()));
        account.setActive(false);
        accountRepository.save(account);
    }
}
