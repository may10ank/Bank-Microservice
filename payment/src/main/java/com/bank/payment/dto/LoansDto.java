package com.bank.payment.dto;

import lombok.Data;

import java.time.LocalDate;


@Data
public class LoansDto {
    private String mobileNumber;
    private String loanNumber;
    private String loanType;
    private double totalLoan;
    private double amountPaid;
    private double outstandingAmount;
    private double interestRate;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private double monthlyEmiAmount;
    private int years;
    private boolean isActive = true;
    private String accountNumber;
    private String customerName;
    private String email;
    private int emiDay;
}
