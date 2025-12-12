package com.bank.payment.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CheckPinDto {
    private String cardNumber;
    private String pin;
}
