package com.bank.payment.controller;

import com.bank.payment.dto.*;
import com.bank.payment.entity.Payment;
import com.bank.payment.service.PaymentService;
import com.bank.payment.service.client.LoansFeignClient;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/payment")
@Validated
public class PaymentController {
    @Autowired
    private PaymentService paymentService;
    @Autowired
    private PaymentContactInfoDto paymentContactInfoDto;
    @Autowired
    private LoansFeignClient loansFeignClient;

    @PostMapping("/transfer")
    public ResponseEntity<PaymentDto> bankTransfer(@Valid @RequestBody FundTransferDto fundTransferDto) {
        PaymentDto payment = paymentService.bankTransfer(fundTransferDto);
        return new ResponseEntity<>(payment, HttpStatus.OK);
    }

    @PostMapping("/process-emi")
    public ResponseEntity<String> processEmi(@RequestParam int day) {
        List<LoansDto> dueLoans =loansFeignClient.getDueLoansOnDay(day).getBody();
        paymentService.payMonthlyLoanEmi(dueLoans);
        return new ResponseEntity<>("emi processing started successfully",HttpStatus.OK);
    }

    @PostMapping("/payByCard")
    public ResponseEntity<CardPaymentDto> payByCard(@Valid @RequestBody CardPaymentRequestDto cardPaymentRequestDto){
        CardPaymentDto cardPaymentDto=paymentService.payByCard(cardPaymentRequestDto);
        if(cardPaymentDto.getStatus().equals("FAILED")){
            return new ResponseEntity<>(cardPaymentDto,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>(cardPaymentDto,HttpStatus.OK);

    }

    @GetMapping("/transaction/monthly")
    public List<TransactionDetailsDto> getTransactionByMonth(@RequestParam String cardNumber,@RequestParam int month,@RequestParam int year){
         List<TransactionDetailsDto> transactionDetailsDtos=paymentService.getTransactionByMonth(cardNumber,month,year);
         return transactionDetailsDtos;
    }
    @Value("${build.version}")
    private String buildVersion;

    @GetMapping("/build-info")
    public ResponseEntity<String> getBuildInfo() {
        return new ResponseEntity<>(buildVersion,HttpStatus.OK);
    }

    @GetMapping("/contact-info")
    public ResponseEntity<PaymentContactInfoDto> getContactInfo() {
        return new ResponseEntity<>(paymentContactInfoDto,HttpStatus.OK);
    }


}
