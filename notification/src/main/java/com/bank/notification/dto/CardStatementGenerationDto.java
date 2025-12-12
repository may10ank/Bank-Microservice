package com.bank.notification.dto;

public record CardStatementGenerationDto(String cardNumber, String customerName, String email, int month, int year, double totalSpent){

}
