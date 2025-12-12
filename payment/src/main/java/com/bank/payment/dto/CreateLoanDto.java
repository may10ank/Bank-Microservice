package com.bank.payment.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CreateLoanDto {
    @NotEmpty(message = "Mobile Number can not be a null or empty")
    @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile Number must be 10 digits")
    private String mobileNumber;
    @NotEmpty(message = "please specify the loan type")
    private String loanType;
    @Positive(message = "Total loan amount should be greater than zero")
    private int totalLoan;
    @Positive(message = "Interest Rate should be greater than zero")
    private double interestRate;
    @Positive(message = "years should be greater than zero")
    private int years;
}
