package com.bank.notification.dto;

import java.time.LocalDate;

public record CardBillPaymentEmailDto(String cardNumber, String customerName, String email, int month, int year, double amountPaid,
                                      LocalDate paymentDate) {
}
