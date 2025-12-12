package com.bank.payment.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class FundTransferDto {
    @NotNull(message = "Please enter the Account number of the sender")
    private String fromAccountNumber;
    @NotNull(message = "Please enter the Account number of the receiver")
    private String toAccountNumber;
    @Positive(message = "please enter a positive amount")
    private double amount;

}
