package com.bank.payment.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PaymentDto {
    @NotEmpty(message = "Please enter the Account number of the sender")
    private String fromAccount;
    @NotEmpty(message = "Please enter the Account number of the receiver")
    private String toAccount;
    @Positive(message = "please enter a positive amount")
    private double amount;
    private String paymentType;
    private LocalDateTime paymentDate;
    private String status;
    private String referenceId;
}
