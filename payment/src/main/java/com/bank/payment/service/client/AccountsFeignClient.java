package com.bank.payment.service.client;

import com.bank.payment.dto.Account;
import com.bank.payment.dto.AccountDto;
import com.bank.payment.dto.ResponseDto;
import com.bank.payment.dto.UpdateAccountBalanceDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "accounts",fallback = AccountFallback.class)
public interface AccountsFeignClient {
    @GetMapping("/api/account/fetch")
    public ResponseEntity<AccountDto> fetchAccountDetails(@RequestParam String accountNumber);

        @PutMapping("/api/account/updateBalance")
    public ResponseEntity<ResponseDto> updateBalance(@RequestBody UpdateAccountBalanceDto updateAccountBalanceDto);

    @GetMapping("/api/account/fetch/accountNumber")
    public ResponseEntity<Account> fetchAllAccountDetails(@RequestParam String accountNumber);

    }
