package com.bank.accounts.service.client;

import com.bank.accounts.dto.LoansDto;
import jakarta.validation.constraints.Pattern;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "loans",fallback = LoansFallback.class)
public interface LoansFeignClient {
    @GetMapping("/api/loans/fetch/mobile")
    public ResponseEntity<List<LoansDto>> getLoanDetailsByMobileNumber(@RequestParam String mobileNumber);
}
