package com.bank.cards.dto;

public record AmountDebitCreditDto(String customerName, String email, String receiverName, double amount, String accountNumber, String transactionId, String receiverAccountNumber){
}
