package com.bank.payment.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionDetailsDto {
    private String merchantName;
    private double amount;
    private LocalDateTime time;
    private String status;
    private String referenceId;

}
