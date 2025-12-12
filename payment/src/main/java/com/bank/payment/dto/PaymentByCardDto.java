package com.bank.payment.dto;

import java.time.LocalDateTime;

public record PaymentByCardDto(String cardNumber, double amount, String merchantName, LocalDateTime PaymentDate, String transactionId, String customerName, String email) {
}
