package com.bank.accounts.service.client;

import com.bank.accounts.dto.CardsDto;
import jakarta.validation.constraints.Pattern;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "cards",fallback = CardsFallback.class)
public interface CardsFeignClient {
    @GetMapping("/api/card/fetch/mobile")
    public ResponseEntity<List<CardsDto>> getCardsByMobile(@RequestParam String mobileNumber);
}

