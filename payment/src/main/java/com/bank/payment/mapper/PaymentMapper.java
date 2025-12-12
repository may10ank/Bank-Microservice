package com.bank.payment.mapper;

import com.bank.payment.dto.CardPaymentDto;
import com.bank.payment.dto.LoanPaymentDto;
import com.bank.payment.dto.PaymentDto;
import com.bank.payment.dto.TransactionDetailsDto;
import com.bank.payment.entity.CardPayment;
import com.bank.payment.entity.LoanPayment;
import com.bank.payment.entity.Payment;

public class PaymentMapper {

    public static PaymentDto mapToPaymentDto(Payment payment) {
        PaymentDto paymentDto=new PaymentDto();
        paymentDto.setFromAccount(payment.getFromAccount());
        paymentDto.setToAccount(payment.getToAccount());
        paymentDto.setAmount(payment.getAmount());
        paymentDto.setStatus(payment.getStatus());
        paymentDto.setPaymentDate(payment.getPaymentDate());
        paymentDto.setPaymentType(payment.getPaymentType());
        paymentDto.setReferenceId(payment.getReferenceId());
        return paymentDto;
    }

    public static LoanPaymentDto mapToLoanPaymentDto(LoanPayment loanPayment) {
        LoanPaymentDto loanPaymentDto=new LoanPaymentDto();
        loanPaymentDto.setFromAccount(loanPayment.getFromAccount());
        loanPaymentDto.setLoanNumber(loanPayment.getLoanNumber());
        loanPaymentDto.setLoanNumber(loanPayment.getLoanNumber());
        loanPaymentDto.setAmount(loanPayment.getAmount());
        loanPaymentDto.setStatus(loanPayment.getStatus());
        loanPaymentDto.setPaymentDate(loanPayment.getPaymentDate());
        loanPaymentDto.setPaymentType(loanPayment.getPaymentType());
        loanPaymentDto.setReferenceId(loanPayment.getReferenceId());
        return loanPaymentDto;
    }

    public static CardPaymentDto mapToCardPaymentDto(CardPayment cardPayment) {
        CardPaymentDto cardPaymentDto=new CardPaymentDto();
        cardPaymentDto.setMerchantName(cardPayment.getMerchantName());
        cardPaymentDto.setCardNumber(cardPayment.getCardNumber());
        cardPaymentDto.setToAccount(cardPayment.getToAccount());
        cardPaymentDto.setAmount(cardPayment.getAmount());
        cardPaymentDto.setStatus(cardPayment.getStatus());
        cardPaymentDto.setPaymentDate(cardPayment.getPaymentDate());
        cardPaymentDto.setPaymentType(cardPayment.getPaymentType());
        cardPaymentDto.setReferenceId(cardPayment.getReferenceId());
        return cardPaymentDto;
    }

    public static TransactionDetailsDto mapToTransactionDetailsDto(CardPayment cardPayment) {
        TransactionDetailsDto transactionDetailsDto=new TransactionDetailsDto();
        transactionDetailsDto.setMerchantName(cardPayment.getMerchantName());
        transactionDetailsDto.setAmount(cardPayment.getAmount());
        transactionDetailsDto.setTime(cardPayment.getPaymentDate());
        transactionDetailsDto.setStatus(cardPayment.getStatus());
        transactionDetailsDto.setReferenceId(cardPayment.getReferenceId());
        return transactionDetailsDto;
    }



//    public static Loans mapToLoans(LoansDto loansDto, Loans loans) {
//        loans.setLoanNumber(loansDto.getLoanNumber());
//        loans.setLoanType(loansDto.getLoanType());
//        loans.setMobileNumber(loansDto.getMobileNumber());
//        loans.setTotalLoan(loansDto.getTotalLoan());
//        loans.setAmountPaid(loansDto.getAmountPaid());
//        loans.setOutstandingAmount(loansDto.getOutstandingAmount());
//        return loans;
//    }

}
