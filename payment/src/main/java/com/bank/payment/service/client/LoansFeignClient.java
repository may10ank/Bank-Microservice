package com.bank.payment.service.client;

import com.bank.payment.dto.LoansDto;
import com.bank.payment.dto.ResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "loans",fallback = LoansFallback.class)
public interface LoansFeignClient {
    @GetMapping("/api/loans/fetchDuePayment")
    public ResponseEntity<List<LoansDto>> getDueLoansOnDay(@RequestParam int day);

    @PostMapping("/api/loans/payEmi")
    public ResponseEntity<ResponseDto> payEmi(@RequestParam String loanNumber);

}
