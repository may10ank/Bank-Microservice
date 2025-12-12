package com.bank.loans.service.client;

import com.bank.loans.dto.CustomerDto;
import jakarta.validation.constraints.Pattern;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name="accounts",fallback = AccountFallback.class)
public interface AccountFeignClient {
    @GetMapping("/api/account/fetch/mobile")
    public ResponseEntity<CustomerDto> fetchAccountDetailsByMobile(@RequestParam String mobileNumber);

    }
