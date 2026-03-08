package com.returngis.pulse.service;

import com.returngis.pulse.dto.AccountDTO;
import com.returngis.pulse.dto.PagedResponse;
import com.returngis.pulse.exception.ResourceNotFoundException;
import com.returngis.pulse.mapper.AccountMapper;
import com.returngis.pulse.model.Account;
import com.returngis.pulse.model.AccountType;
import com.returngis.pulse.repository.AccountRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AccountServiceImplTest {

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private AccountMapper accountMapper;

    @InjectMocks
    private AccountServiceImpl accountService;

    private Account sampleAccount() {
        Account account = new Account("ES7620770024003102575766", "Ana García López");
        account.setId(1L);
        account.setBalance(new BigDecimal("15430.50"));
        account.setType(AccountType.CHECKING);
        account.setCurrency("EUR");
        account.setActive(true);
        return account;
    }

    private AccountDTO sampleDTO() {
        return new AccountDTO(
                1L,
                "ES7620770024003102575766",
                "Ana García López",
                new BigDecimal("15430.50"),
                AccountType.CHECKING,
                "EUR",
                true,
                LocalDateTime.now());
    }

    @Test
    void getAllAccounts_returnsPaginatedResponse() {
        Account account = sampleAccount();
        AccountDTO dto = sampleDTO();
        Pageable pageable = PageRequest.of(0, 10, Sort.by("holderName").ascending());
        Page<Account> page = new PageImpl<>(List.of(account), pageable, 1);

        when(accountRepository.findAll(pageable)).thenReturn(page);
        when(accountMapper.toDTO(account)).thenReturn(dto);

        PagedResponse<AccountDTO> result = accountService.getAllAccounts(0, 10);

        assertThat(result.content()).hasSize(1);
        assertThat(result.content().get(0).holderName()).isEqualTo("Ana García López");
        assertThat(result.totalElements()).isEqualTo(1);
        assertThat(result.page()).isZero();
    }

    @Test
    void getAccountById_returnsAccount_whenFound() {
        Account account = sampleAccount();
        AccountDTO dto = sampleDTO();

        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));
        when(accountMapper.toDTO(account)).thenReturn(dto);

        AccountDTO result = accountService.getAccountById(1L);

        assertThat(result.id()).isEqualTo(1L);
        assertThat(result.accountNumber()).isEqualTo("ES7620770024003102575766");
    }

    @Test
    void getAccountById_throwsResourceNotFoundException_whenNotFound() {
        when(accountRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> accountService.getAccountById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Account")
                .hasMessageContaining("99");
    }

    @Test
    void deleteAccount_setsActiveToFalse() {
        Account account = sampleAccount();
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));
        when(accountRepository.save(any(Account.class))).thenReturn(account);

        accountService.deleteAccount(1L);

        assertThat(account.isActive()).isFalse();
        verify(accountRepository).save(account);
    }
}
