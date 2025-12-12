package com.bank.cards.service.client;

import com.bank.cards.dto.TransactionDetailsDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PaymentFallback implements PaymentFeignClient{
    @Override
    public List<TransactionDetailsDto> getTransactionByMonth(String cardNumber, int month, int year) {
        return new ArrayList<>();
    }
}
