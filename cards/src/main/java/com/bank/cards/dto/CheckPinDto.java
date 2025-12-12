package com.bank.cards.dto;

import lombok.Data;

@Data
public class CheckPinDto {
    private String cardNumber;
    private String pin;
}
