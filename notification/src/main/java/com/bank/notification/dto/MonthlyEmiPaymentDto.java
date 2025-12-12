package com.bank.notification.dto;

import java.time.LocalDateTime;

public record MonthlyEmiPaymentDto (String customerName, String email, String loanNumber, String referenceId,
                                   LocalDateTime paymentDate,double amount){
}
