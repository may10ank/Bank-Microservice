package com.bank.payment.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LoanPaymentDto {
    @NotEmpty(message = "Please enter the Account number of the sender")
    private String fromAccount;
    @NotEmpty(message = "Please enter the loan number of the customer")
    private String loanNumber;
    @Positive(message = "please enter a positive amount")
    private double amount;
    private String paymentType;
    private LocalDateTime paymentDate;
    private String status;
    private String referenceId;
}
