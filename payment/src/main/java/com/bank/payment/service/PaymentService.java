package com.bank.payment.service;

import com.bank.payment.dto.*;
import com.bank.payment.entity.CardPayment;
import com.bank.payment.entity.CardStatement;
import com.bank.payment.entity.LoanPayment;
import com.bank.payment.entity.Payment;
import com.bank.payment.mapper.PaymentMapper;
import com.bank.payment.repository.CardPaymentRepository;
import com.bank.payment.repository.LoanPaymentRepository;
import com.bank.payment.repository.PaymentRepository;
import com.bank.payment.service.client.AccountsFeignClient;
import com.bank.payment.service.client.CardsFeignClient;
import com.bank.payment.service.client.LoansFeignClient;
import jakarta.transaction.Transaction;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

import java.security.PublicKey;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class PaymentService {
    @Autowired
    private PaymentRepository paymentRepository;
    @Autowired
    private LoanPaymentRepository loanPaymentRepository;
    @Autowired
    private AccountsFeignClient accountsFeignClient;
    @Autowired
    private LoansFeignClient loansFeignClient;
    @Autowired
    private CardPaymentRepository cardPaymentRepository;
    @Autowired
    private CardsFeignClient cardsFeignClient;
    @Autowired
    private StreamBridge streamBridge;


    @Transactional
    public PaymentDto bankTransfer(FundTransferDto fundTransferDto) {
        Long referenceId1 = (100000L + new Random().nextInt(900000));
        String referenceId=Long.toString(referenceId1);

        Payment payment=new Payment();
        payment.setFromAccount(fundTransferDto.getFromAccountNumber());
        payment.setToAccount(fundTransferDto.getToAccountNumber());
        payment.setAmount(fundTransferDto.getAmount());
        payment.setPaymentType("Bank Transfer");
        payment.setPaymentDate(LocalDateTime.now());
        AccountDto toAccountDto=accountsFeignClient.fetchAccountDetails(fundTransferDto.getToAccountNumber()).getBody();
        AccountDto fromAccountDto=accountsFeignClient.fetchAccountDetails(fundTransferDto.getFromAccountNumber()).getBody();
        Account fromAccount=accountsFeignClient.fetchAllAccountDetails(fundTransferDto.getFromAccountNumber()).getBody();
        Account toAccount=accountsFeignClient.fetchAllAccountDetails(fundTransferDto.getToAccountNumber()).getBody();
        if(fundTransferDto.getAmount()>fromAccountDto.getBalance()){
            throw new RuntimeException("Insufficient Balance");
        }
        try{
            double newFromBalance=fromAccountDto.getBalance()-fundTransferDto.getAmount();
            double newToBalance=toAccountDto.getBalance()+fundTransferDto.getAmount();
            accountsFeignClient.updateBalance(new UpdateAccountBalanceDto(fromAccountDto.getAccountNumber(),newFromBalance));
            accountsFeignClient.updateBalance(new UpdateAccountBalanceDto(toAccountDto.getAccountNumber(),newToBalance));
            payment.setStatus("SUCCESS");
            payment.setReferenceId(referenceId);
            streamBridge.send("sendDebitedAmount-out-0",new AmountDebitCreditDto(fromAccount.getCustomer().getName(), fromAccount.getCustomer().getEmail(), toAccount.getCustomer().getName(), fundTransferDto.getAmount(), String.valueOf(fromAccountDto.getAccountNumber()), referenceId,""));
            streamBridge.send("sendCreditedAmount-out-0",new AmountDebitCreditDto(toAccount.getCustomer().getName(), toAccount.getCustomer().getEmail(), fromAccount.getCustomer().getName(), fundTransferDto.getAmount(), "", referenceId, String.valueOf(toAccountDto.getAccountNumber())));


        }catch (Exception e){
            accountsFeignClient.updateBalance(new UpdateAccountBalanceDto(fromAccountDto.getAccountNumber(), fromAccountDto.getBalance()));
            accountsFeignClient.updateBalance(new UpdateAccountBalanceDto(toAccountDto.getAccountNumber(), toAccountDto.getBalance()));
            payment.setStatus("FAILED");
         throw new RuntimeException("Transaction Failed",e);
        }
        paymentRepository.save(payment);
        return PaymentMapper.mapToPaymentDto(payment);
    }

    @Transactional
    public void payMonthlyLoanEmi(List<LoansDto> loansDto) {
        for (LoansDto loansDto1 : loansDto) {
            LoanPayment loanPayment=new LoanPayment();
            Long referenceId1 = (100000L + new Random().nextInt(900000));
            String referenceId=Long.toString(referenceId1);
            loanPayment.setFromAccount(loansDto1.getAccountNumber());
            loanPayment.setLoanNumber(loansDto1.getLoanNumber());
            loanPayment.setAmount(loansDto1.getMonthlyEmiAmount());
            loanPayment.setPaymentType("Loan Emi");
            loanPayment.setPaymentDate(LocalDateTime.now());
            loanPayment.setReferenceId(referenceId);
            AccountDto accountDto=accountsFeignClient.fetchAccountDetails(loansDto1.getAccountNumber()).getBody();
            try{
                if (accountDto.getBalance()<loansDto1.getMonthlyEmiAmount()){
                    loanPayment.setStatus("FAILED");
                    loanPaymentRepository.save(loanPayment);
                    continue;
                }
                double newBalance= accountDto.getBalance()- loansDto1.getMonthlyEmiAmount();
                accountsFeignClient.updateBalance(new UpdateAccountBalanceDto(accountDto.getAccountNumber(),newBalance));
                loansFeignClient.payEmi(loansDto1.getLoanNumber());
                loanPayment.setStatus("SUCCESS");
                loanPaymentRepository.save(loanPayment);
                streamBridge.send("sendMonthlyEmiPayment",new MonthlyEmiPaymentDto(loansDto1.getCustomerName(), loansDto1.getEmail(), loansDto1.getLoanNumber(), referenceId,LocalDateTime.now(),loansDto1.getMonthlyEmiAmount()));
            }catch (Exception e){
                accountsFeignClient.updateBalance(new UpdateAccountBalanceDto(accountDto.getAccountNumber(),accountDto.getBalance()));
                loanPayment.setStatus("FAILED");
                loanPaymentRepository.save(loanPayment);
            }
        }
    }

    @Transactional
    public CardPaymentDto payByCard(CardPaymentRequestDto cardPaymentRequestDto) {
        CardPayment cardPayment = new CardPayment();
        cardPayment.setCardNumber(cardPaymentRequestDto.getCardNumber());
        cardPayment.setToAccount(cardPaymentRequestDto.getAccountNumber());
        cardPayment.setAmount(cardPaymentRequestDto.getAmount());
        cardPayment.setMerchantName(cardPaymentRequestDto.getMerchantName());
        cardPayment.setPaymentType("Card Payment");
        cardPayment.setPaymentDate(LocalDateTime.now());
        Long referenceId1 = (100000L + new Random().nextInt(900000));
        String referenceId = Long.toString(referenceId1);
        cardPayment.setReferenceId(referenceId);
        CardsDto cardsDto = cardsFeignClient.getCardByNumber(cardPaymentRequestDto.getCardNumber()).getBody();
        AccountDto toAccountDto=accountsFeignClient.fetchAccountDetails(cardPaymentRequestDto.getAccountNumber()).getBody();
        try {
            if (!cardsDto.isEnabled()) {
                throw new RuntimeException("Card is disabled");
            }
            if (cardsDto.getExpiryDate().isBefore(LocalDate.now())) {
                throw new RuntimeException("card is Expired");
            }
            if (cardsDto.getAvailableAmount() < cardPaymentRequestDto.getAmount()) {
                throw new RuntimeException("Insufficient Card Limit");
            }
            if(!cardsFeignClient.checkPin(new CheckPinDto(cardPaymentRequestDto.getCardNumber(),cardPaymentRequestDto.getPin()))){
               throw new RuntimeException("Please enter correct pin");
            }
            double newToBalance=toAccountDto.getBalance()+cardPaymentRequestDto.getAmount();
            accountsFeignClient.updateBalance(new UpdateAccountBalanceDto(Long.parseLong(cardPaymentRequestDto.getAccountNumber()), newToBalance));
            cardsFeignClient.updateCardLimit(new UpdateCardLimitDto(cardPaymentRequestDto.getCardNumber(), cardPaymentRequestDto.getAmount()));
            cardPayment.setStatus("SUCCESS");
            cardPaymentRepository.save(cardPayment);
            streamBridge.send("sendPaymentByCard",new PaymentByCardDto(cardPaymentRequestDto.getCardNumber(), cardPaymentRequestDto.getAmount(),cardPaymentRequestDto.getMerchantName(),LocalDateTime.now(),referenceId,cardsDto.getCustomerName(),cardsDto.getEmail()));
        } catch (Exception e) {
            accountsFeignClient.updateBalance(new UpdateAccountBalanceDto(Long.parseLong(cardPaymentRequestDto.getAccountNumber()),toAccountDto.getBalance()));
            cardsFeignClient.updateCardLimit(new UpdateCardLimitDto(cardPaymentRequestDto.getCardNumber(), 0.0));
            cardPayment.setStatus("FAILED");
            cardPaymentRepository.save(cardPayment);
            throw new RuntimeException(e.getMessage());
        }
      return PaymentMapper.mapToCardPaymentDto(cardPayment);
    }

    public List<TransactionDetailsDto> getTransactionByMonth(String cardNumber,int month,int year){
        LocalDateTime start=LocalDate.of(year,month,1).atStartOfDay();
        LocalDateTime end=start.plusMonths(1).minusNanos(1);
        List<TransactionDetailsDto>transactionDetailsDto=cardPaymentRepository.findByCardNumberAndPaymentDateBetweenAndStatus(cardNumber,start,end,"SUCCESS").stream()
                .map(PaymentMapper::mapToTransactionDetailsDto).collect(Collectors.toList());
        return transactionDetailsDto;
    }
}
