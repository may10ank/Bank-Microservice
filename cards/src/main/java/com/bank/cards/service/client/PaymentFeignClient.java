package com.bank.cards.service.client;

import com.bank.cards.dto.TransactionDetailsDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "payment",fallback = PaymentFallback.class)
public interface PaymentFeignClient {
    @GetMapping("/api/payment/transaction/monthly")
    public List<TransactionDetailsDto> getTransactionByMonth(@RequestParam String cardNumber, @RequestParam int month, @RequestParam int year);
}
