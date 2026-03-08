package com.returngis.pulse.dto;

import com.returngis.pulse.model.AccountType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateAccountRequest(
        @NotBlank @Size(min = 2, max = 200) String holderName,
        AccountType type,
        @Size(max = 3) String currency) {
}
