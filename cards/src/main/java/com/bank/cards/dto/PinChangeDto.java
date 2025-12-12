package com.bank.cards.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class PinChangeDto {
    @NotEmpty(message = "please enter card number")
    @Pattern(regexp = "^\\d{16}$", message = "Card number must be exactly 16 digits")
    private String cardNumber;
    @Pattern(regexp = "^\\d{4}$",message = "Pin should be only four digits")
    @NotEmpty
    private String oldPin;
    @Pattern(regexp = "^\\d{4}$",message = "Pin should be only four digits")
    @NotEmpty
    private String newPin;
}
