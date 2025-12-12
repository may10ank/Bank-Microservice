package com.bank.loans.entity;

import jakarta.persistence.*;
import lombok.*;

import javax.security.auth.login.AccountException;
import java.time.LocalDate;

@Entity
@Data
public class Loans {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long loanId;
	@Column(nullable = false, unique = true)
	private String loanNumber;
	@Column(nullable = false)
	private String mobileNumber;
	private String loanType;
	private double totalLoan;
	private double amountPaid;
	private double outstandingAmount;
	private double interestRate;
	private double monthlyEmiAmount;
	private LocalDate issueDate;
	private LocalDate dueDate;
	private int years;
	private boolean isActive = true;
	private String accountNumber;
	private String customerName;
	private String email;
	private int emiDay;
}
