package com.bank.payment.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CardPaymentDto {
    private String cardNumber;
    private String toAccount;
    private String merchantName;

    private double amount;
    private String paymentType;
    private LocalDateTime paymentDate;
    private String status;
    private String referenceId;

}
