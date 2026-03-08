package com.returngis.pulse.service;

import com.returngis.pulse.dto.AccountDTO;
import com.returngis.pulse.dto.CreateAccountRequest;
import com.returngis.pulse.dto.PagedResponse;

import java.util.List;

public interface AccountService {

    PagedResponse<AccountDTO> getAllAccounts(int page, int size);

    List<AccountDTO> getActiveAccounts();

    AccountDTO getAccountById(Long id);

    AccountDTO createAccount(CreateAccountRequest request);

    AccountDTO updateAccount(Long id, CreateAccountRequest request);

    void deleteAccount(Long id);
}
