package com.bank.cards.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.context.annotation.Primary;

@Data
public class CardBillPaymentDto {
    @NotNull(message = "Id of the statement is required")
    private int statementId;
    @NotEmpty(message = "Please enter the Account Number through which payment is deducted")
    private String accountNumber;
}
