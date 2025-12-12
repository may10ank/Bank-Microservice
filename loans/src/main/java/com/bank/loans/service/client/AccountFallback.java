package com.bank.loans.service.client;

import com.bank.loans.dto.CustomerDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class AccountFallback implements AccountFeignClient{
    @Override
    public ResponseEntity<CustomerDto> fetchAccountDetailsByMobile(String mobileNumber) {
        return new ResponseEntity<>(new CustomerDto(), HttpStatus.SERVICE_UNAVAILABLE);
    }
}
