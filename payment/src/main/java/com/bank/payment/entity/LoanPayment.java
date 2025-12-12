package com.bank.payment.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class LoanPayment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotEmpty(message = "Please enter the loan number of the customer")
    private String loanNumber;
    @NotEmpty(message = "Please enter the Account number of the sender")
    private String fromAccount;
    @Positive(message = "please enter a positive amount")
    private double amount;
    private String paymentType;
    private LocalDateTime paymentDate;
    private String status;
    private String referenceId;

}
