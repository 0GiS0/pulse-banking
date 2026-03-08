package com.returngis.pulse.mapper;

import com.returngis.pulse.dto.AccountDTO;
import com.returngis.pulse.dto.CreateAccountRequest;
import com.returngis.pulse.model.Account;
import com.returngis.pulse.model.AccountType;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Random;

@Component
public class AccountMapper {

    private final Random random = new Random();

    public AccountDTO toDTO(Account account) {
        return new AccountDTO(
                account.getId(),
                account.getAccountNumber(),
                account.getHolderName(),
                account.getBalance(),
                account.getType(),
                account.getCurrency(),
                account.isActive(),
                account.getCreatedAt());
    }

    public Account toEntity(CreateAccountRequest request) {
        Account account = new Account();
        account.setAccountNumber(generateAccountNumber());
        account.setHolderName(request.holderName());
        account.setBalance(BigDecimal.ZERO);
        account.setType(request.type() != null ? request.type() : AccountType.CHECKING);
        account.setCurrency(request.currency() != null ? request.currency() : "EUR");
        account.setActive(true);
        account.setCreatedAt(LocalDateTime.now());
        return account;
    }

    private String generateAccountNumber() {
        StringBuilder sb = new StringBuilder("ES");
        for (int i = 0; i < 22; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }
}
