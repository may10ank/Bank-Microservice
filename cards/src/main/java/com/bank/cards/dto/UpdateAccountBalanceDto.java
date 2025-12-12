package com.bank.cards.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UpdateAccountBalanceDto {
    private Long accountNumber;
    private double newBalance;
}
