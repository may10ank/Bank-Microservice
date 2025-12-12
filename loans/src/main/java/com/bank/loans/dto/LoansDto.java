package com.bank.loans.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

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
