package com.bank.cards.constants;

public final class CardsConstants {

    private CardsConstants() {
    }

    public static final String  CREDIT_CARD = "Credit Card";
    public static final int  NEW_CARD_LIMIT = 1_00_000;
    public static final String  STATUS_201 = "201";
    public static final String  MESSAGE_201 = "Card created successfully";
    public static final String  MESSAGE_201_P = "Pin change Successfully";
    public static final String  MESSAGE_201_L = "Limit change Successfully";
    public static final String  MESSAGE_201_D = "Card disabled successfully";
    public static final String  STATUS_200 = "200";
    public static final String  MESSAGE_200 = "Request processed successfully";
    public static final String  STATUS_404 = "404";
    public static final String  STATUS_500 = "500";
    public static final String  MESSAGE_500_CHANGEPIN= "Pin couldn't be changed please try again after sometime";
    public static final String  MESSAGE_500_CHANGELIMIT= "Limit couldn't be updated please try again after sometime";
    public static final String  MESSAGE_500_DISABLED= "Card couldn't be disabled please try again after sometime";
    public static final String  MESSAGE_404_DELETE= "Card not found or could not be deleted";

}
