package com.bank.payment.service.client;

import com.bank.payment.dto.AccountDto;
import com.bank.payment.dto.ResponseDto;
import com.bank.payment.dto.UpdateAccountBalanceDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class AccountFallback implements AccountsFeignClient{
    @Override
    public ResponseEntity<AccountDto> fetchAccountDetails(String accountNumber) {
        return new ResponseEntity<>(new AccountDto(), HttpStatus.SERVICE_UNAVAILABLE);
    }

    @Override
    public ResponseEntity<ResponseDto> updateBalance(UpdateAccountBalanceDto updateAccountBalanceDto) {
        return new ResponseEntity<>(new ResponseDto("502","Service is unavaible please try again after soem time"),HttpStatus.SERVICE_UNAVAILABLE);
    }
}
