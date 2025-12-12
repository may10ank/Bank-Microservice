package com.bank.payment.constants;

public final class PaymentConstants {

    private PaymentConstants() {
        // restrict instantiation
    }

    public static final String  HOME_LOAN = "Home Loan";
    public static final int  NEW_LOAN_LIMIT = 1_00_000;
    public static final String  STATUS_201 = "201";
    public static final String  MESSAGE_201 = "Loan created successfully";
    public static final String  STATUS_200 = "200";
    public static final String  MESSAGE_200 = "Request processed successfully";
    public static final String  STATUS_404 = "404";
    public static final String  MESSAGE_404= "Loan not found or could not be deleted";

}
