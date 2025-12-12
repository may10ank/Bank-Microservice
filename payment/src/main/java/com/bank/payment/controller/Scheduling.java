package com.bank.payment.controller;

import com.bank.payment.dto.LoansDto;
import com.bank.payment.service.PaymentService;
import com.bank.payment.service.client.LoansFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@EnableScheduling
public class Scheduling {
    @Autowired
    LoansFeignClient loansFeignClient;
    @Autowired
    PaymentService paymentService;

    @Scheduled(cron = "0 0 10 * * ?")
    public void scheduleLoanPayment(){
        int day= LocalDateTime.now().getDayOfMonth();
        List<LoansDto> loansDtos=loansFeignClient.getDueLoansOnDay(day).getBody();
        paymentService.payMonthlyLoanEmi(loansDtos);
    }
}
