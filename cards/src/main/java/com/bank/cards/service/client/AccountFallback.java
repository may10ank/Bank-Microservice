package com.bank.cards.service.client;

import com.bank.cards.dto.AccountDto;
import com.bank.cards.dto.ResponseDto;
import com.bank.cards.dto.UpdateAccountBalanceDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class AccountFallback implements AccountFeignClient{
    @Override
    public ResponseEntity<AccountDto> fetchAccountDetails(String accountNumber) {
        return null;
    }

    @Override
    public ResponseEntity<ResponseDto> updateBalance(UpdateAccountBalanceDto updateAccountBalanceDto) {
        return new ResponseEntity<>(new ResponseDto("503","Account service is done,Balance couldn't be updated"),HttpStatus.SERVICE_UNAVAILABLE);
    }
}
