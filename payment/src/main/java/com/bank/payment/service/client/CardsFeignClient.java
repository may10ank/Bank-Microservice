package com.bank.payment.service.client;

import com.bank.payment.dto.CardsDto;
import com.bank.payment.dto.CheckPinDto;
import com.bank.payment.dto.ResponseDto;
import com.bank.payment.dto.UpdateCardLimitDto;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "cards",fallback = CardsFallback.class)
public interface CardsFeignClient {

    @GetMapping("/api/card/fetch")
    public ResponseEntity<CardsDto> getCardByNumber(@RequestParam String cardNumber);

    @PutMapping("/api/card/updateCardLimit")
    public ResponseEntity<ResponseDto> updateCardLimit(@RequestBody UpdateCardLimitDto updateCardLimitDto);

    @PostMapping("/api/card/checkPin")
    public boolean checkPin(@RequestBody CheckPinDto checkPinDto);

    }
