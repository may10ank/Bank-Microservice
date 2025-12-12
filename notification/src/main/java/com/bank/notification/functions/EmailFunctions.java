package com.bank.notification.functions;


import com.bank.notification.dto.*;
import com.bank.notification.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class EmailFunctions {
    @Autowired
    EmailService emailService;
    @Bean
    public Consumer<AccountCreationDto> accountCreationEmail(){
        return accountCreationDto -> {
            emailService.sendAccountCreationEmail(accountCreationDto);
        };
    }

    @Bean
    public Consumer<CardStatementGenerationDto> cardStatementEmail(){
        return cardStatementGenerationDto -> {
            emailService.sendCardStatementGenerationEmail(cardStatementGenerationDto);
        };
    }
    @Bean
    public Consumer<CardBillPaymentEmailDto> cardBillPaymentEmail(){
        return cardBillPaymentEmailDto -> {
            emailService.sendCardBillPaymentEmail(cardBillPaymentEmailDto);
        };
    }
    @Bean
    public Consumer<PaymentByCardDto> paymentByCardEmail(){
        return paymentByCardDto -> {
            emailService.sendPaymentByCardEmail(paymentByCardDto);
        };
    }

    @Bean
    public Consumer<MonthlyEmiPaymentDto> monthlyEmiPaymentEmail(){
        return monthlyEmiPaymentDto -> {
            emailService.sendMonthlyLoanEmiEmail(monthlyEmiPaymentDto);
        };
    }

    @Bean
    public Consumer<AmountDebitCreditDto> amountDebitedEmail(){
        return amountDebitCreditDto -> {
            emailService.sendAmountDebitedEmail(amountDebitCreditDto);
        };
    }

    @Bean
    public Consumer<AmountDebitCreditDto> amountCreditEmail(){
        return amountDebitCreditDto -> {
            emailService.sendAmountCreditedEmail(amountDebitCreditDto);
        };
    }

}
