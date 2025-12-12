package com.bank.payment.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UpdateCardLimitDto{
    private String cardNumber;
    private double newAmount;

}
