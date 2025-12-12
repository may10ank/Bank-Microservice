package com.bank.accounts.service.client;

import com.bank.accounts.dto.LoansDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class LoansFallback implements LoansFeignClient{
    @Override
    public ResponseEntity<List<LoansDto>> getLoanDetailsByMobileNumber(String mobileNumber) {
        return null;
    }
}
