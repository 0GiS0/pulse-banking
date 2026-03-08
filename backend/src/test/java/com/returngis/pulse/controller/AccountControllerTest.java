package com.returngis.pulse.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.returngis.pulse.dto.AccountDTO;
import com.returngis.pulse.dto.CreateAccountRequest;
import com.returngis.pulse.dto.PagedResponse;
import com.returngis.pulse.model.AccountType;
import com.returngis.pulse.service.AccountService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AccountController.class)
class AccountControllerTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AccountService accountService;

    private AccountDTO sampleAccount() {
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
    void getAllAccounts_returns200() throws Exception {
        PagedResponse<AccountDTO> response = new PagedResponse<>(
                List.of(sampleAccount()), 0, 10, 1, 1, true);

        when(accountService.getAllAccounts(eq(0), eq(10))).thenReturn(response);

        mockMvc.perform(get("/api/accounts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content[0].accountNumber").value("ES7620770024003102575766"))
                .andExpect(jsonPath("$.totalElements").value(1));
    }

    @Test
    void getAccountById_returns200_whenExists() throws Exception {
        when(accountService.getAccountById(1L)).thenReturn(sampleAccount());

        mockMvc.perform(get("/api/accounts/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.holderName").value("Ana García López"));
    }

    @Test
    void createAccount_returns201_withValidBody() throws Exception {
        CreateAccountRequest request = new CreateAccountRequest("Ana García López", AccountType.CHECKING, "EUR");
        when(accountService.createAccount(any(CreateAccountRequest.class))).thenReturn(sampleAccount());

        mockMvc.perform(post("/api/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.holderName").value("Ana García López"));
    }

    @Test
    void createAccount_returns400_withEmptyBody() throws Exception {
        mockMvc.perform(post("/api/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }
}
