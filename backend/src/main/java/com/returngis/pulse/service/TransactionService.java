package com.returngis.pulse.service;

import com.returngis.pulse.dto.CreateTransferRequest;
import com.returngis.pulse.dto.PagedResponse;
import com.returngis.pulse.dto.TransactionDTO;

public interface TransactionService {

    PagedResponse<TransactionDTO> getAllTransactions(int page, int size);

    PagedResponse<TransactionDTO> getTransactionsByAccountId(Long accountId, int page, int size);

    TransactionDTO createTransfer(CreateTransferRequest request);
}
