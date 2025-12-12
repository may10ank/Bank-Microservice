package com.bank.cards.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Cards{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long cardId;
	private String customerName;
	private String email;
	private String mobileNumber;
	private String cardNumber;
	private String cardType;
	private int totalLimit;
	private double amountUsed;
	private double availableAmount;
	private boolean isEnabled = true;
	private LocalDate issueDate ;
	private LocalDate expiryDate;
	private String pin;
	
}
