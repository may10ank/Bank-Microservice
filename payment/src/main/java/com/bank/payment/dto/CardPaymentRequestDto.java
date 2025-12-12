package com.bank.payment.dto;

import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CardPaymentRequestDto {
    private String cardNumber;
    private String accountNumber;
    private String merchantName;

    @Positive(message = "Amount should be positive")
    private double amount;
    private String pin;
}
