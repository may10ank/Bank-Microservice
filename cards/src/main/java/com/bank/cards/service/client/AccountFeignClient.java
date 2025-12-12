package com.bank.cards.service.client;

import com.bank.cards.dto.AccountDto;
import com.bank.cards.dto.ResponseDto;
import com.bank.cards.dto.UpdateAccountBalanceDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "accounts",fallback = AccountFallback.class)
public interface AccountFeignClient{
    @GetMapping("/api/account/fetch")
    public ResponseEntity<AccountDto> fetchAccountDetails(@RequestParam String accountNumber);

    @PutMapping("/api/account/updateBalance")
    public ResponseEntity<ResponseDto> updateBalance(@RequestBody UpdateAccountBalanceDto updateAccountBalanceDto);

}
