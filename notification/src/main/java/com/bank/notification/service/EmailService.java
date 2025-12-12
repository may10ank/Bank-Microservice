package com.bank.notification.service;

import com.bank.notification.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender javaMailSender;

    public void sendAccountCreationEmail(AccountCreationDto accountCreationDto) {
        String subject = "Welcome to Bank - Your Account Has Been Created!";
        String body = "Dear " + accountCreationDto.customerName() + ",\n\n" +
                "Congratulations! Your bank account has been successfully created.\n\n" +
                "Account Number: " + accountCreationDto.accountNumber() + "\n" +
                "Register Mobile Number: " + accountCreationDto.mobileNumber() + "\n" +
                "Register Email: " + accountCreationDto.email() + "\n" +
                "You can now log in and start using our services.\n\n" +
                "Best regards,\n" +
                "Bank Team";

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(accountCreationDto.email());
        message.setSubject(subject);
        message.setText(body);
        javaMailSender.send(message);
    }

    public void sendCardStatementGenerationEmail(CardStatementGenerationDto cardStatementGenerationDto) {
        String subject = "Card Statement for " + cardStatementGenerationDto.month() + " " + cardStatementGenerationDto.year();
        String body =  "Dear " + cardStatementGenerationDto.customerName() + ",\n\n"
                + "Your credit card statement for " + cardStatementGenerationDto.month() + " " + cardStatementGenerationDto.year() + " has been generated.\n"
                + "Card Number: " + cardStatementGenerationDto.cardNumber() + "\n"
                + "Total Spent: ₹" + String.format("%.2f", cardStatementGenerationDto.totalSpent()) + "\n\n"
                + "You can view or download your statement from your online banking account.\n\n"
                + "Thank you for banking with us.\n"
                + "Regards,\n"
                + "Bank Card Services";
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(cardStatementGenerationDto.email());
        message.setSubject(subject);
        message.setText(body);
        javaMailSender.send(message);
    }

    public void sendCardBillPaymentEmail(CardBillPaymentEmailDto cardBillPaymentDto) {
        String subject = "Card Bill Payment Successful - " + cardBillPaymentDto.month() + " " + cardBillPaymentDto.year();
        String body =  "Dear " + cardBillPaymentDto.customerName() + ",\n\n"
                + "We have received your card bill payment successfully.\n"
                + "Card Number: " + cardBillPaymentDto.cardNumber() + "\n"
                + "Billing Month: " + cardBillPaymentDto.month() + " " + cardBillPaymentDto.year() + "\n"
                + "Amount Paid: ₹" + String.format("%.2f", cardBillPaymentDto.amountPaid())
                + "on" + cardBillPaymentDto.paymentDate() + "\n\n"
                + "Thank you for your payment.\n"
                + "You can view your updated card statement in your online banking account.\n\n"
                + "Regards,\n"
                + "Bank Card Services";
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(cardBillPaymentDto.email());
        message.setSubject(subject);
        message.setText(body);
        javaMailSender.send(message);
    }

    public void sendAmountCreditedEmail(AmountDebitCreditDto amountDebitCreditDto) {
        String subject = "Amount Credited to Your Account";
        String body =  "Dear " + amountDebitCreditDto.receiverName() + ",\n\n"
                + "An amount of ₹" + String.format("%.2f", amountDebitCreditDto.amount()) + " has been credited to your account.\n"
                + "Account Number: " + amountDebitCreditDto.receiverAccountNumber() + "\n"
                + "from: " + amountDebitCreditDto.customerName() + "\n"
                + "Transaction ID: " + amountDebitCreditDto.transactionId() + "\n\n"
                + "Thank you for banking with us.\n\n"
                + "Regards,\n"
                + "Bank Account Services";
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(amountDebitCreditDto.email());
        message.setSubject(subject);
        message.setText(body);
        javaMailSender.send(message);
    }

    public void sendAmountDebitedEmail(AmountDebitCreditDto amountDebitCreditDto) {
        String subject = "Amount Debited from Your Account";
        String body = "Dear " + amountDebitCreditDto.customerName() + ",\n\n"
                + "An amount of ₹" + String.format("%.2f", amountDebitCreditDto.amount()) + " has been debited from your account.\n"
                + "Account Number: " + amountDebitCreditDto.accountNumber() + "\n"
                + "to: " + amountDebitCreditDto.receiverName() + "\n"
                + "Transaction ID: " + amountDebitCreditDto.transactionId() + "\n\n"
                + "If this transaction was not initiated by you, please contact our support team immediately.\n\n"
                + "Regards,\n"
                + "Bnak Account Services";
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(amountDebitCreditDto.email());
        message.setSubject(subject);
        message.setText(body);
        javaMailSender.send(message);
    }

    public void sendPaymentByCardEmail(PaymentByCardDto paymentByCardDto) {
        String subject = "Card Payment Successful";
        String body ="Dear " + paymentByCardDto.customerName() + ",\n\n"
                + "Your card payment has been processed successfully.\n\n"
                + "Transaction Details:\n"
                + "----------------------------------\n"
                + "Card Number: " + paymentByCardDto.cardNumber() + "\n"
                + "Amount: ₹" + String.format("%.2f", paymentByCardDto.amount()) + "\n"
                + "Merchant: " + paymentByCardDto.merchantName() + "\n"
                + "Transaction ID: " + paymentByCardDto.transactionId() + "\n"
                + "Status: SUCCESS\n"
                + "----------------------------------\n\n"
                + "Thank you for using your Bank Card.\n\n"
                + "Regards,\n"
                + "Bank Card Services";
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(paymentByCardDto.email());
        message.setSubject(subject);
        message.setText(body);
        javaMailSender.send(message);
    }

    public void sendMonthlyLoanEmiEmail(MonthlyEmiPaymentDto monthlyEmiPaymentDto) {
        String subject = "Monthly Loan EMI Payment Successful";
        String body ="Dear " + monthlyEmiPaymentDto.customerName() + ",\n\n"
                + "Your Loan Emi payment has been processed successfully.\n\n"
                + "Transaction Details:\n"
                + "----------------------------------\n"
                + "LoanNumber: " + monthlyEmiPaymentDto.loanNumber() + "\n"
                + "Amount: ₹" + monthlyEmiPaymentDto.amount()+ "\n"
                + "Transaction ID: " + monthlyEmiPaymentDto.referenceId() + "\n"
                + "Payment Date: " + monthlyEmiPaymentDto.paymentDate() + "\n"
                + "----------------------------------\n\n"
                + "Regards,\n"
                + "Bank Loan Services";
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(monthlyEmiPaymentDto.email());
        message.setSubject(subject);
        message.setText(body);
        javaMailSender.send(message);
    }

}
