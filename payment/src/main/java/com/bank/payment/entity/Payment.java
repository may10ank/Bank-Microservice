package com.bank.payment.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
public class Payment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@NotEmpty(message = "Please enter the Account number of the sender")
	private String fromAccount;
	@NotEmpty(message = "Please enter the Account number of the receiver")
	private String toAccount;
    @Positive(message = "please enter a positive amount")
	private double amount;
	private String paymentType;
	private LocalDateTime paymentDate;
	private String status;
	private String referenceId;
}
