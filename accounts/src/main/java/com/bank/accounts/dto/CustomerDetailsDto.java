package com.bank.accounts.dto;

import lombok.Data;

import java.util.List;

@Data
public class CustomerDetailsDto {
    private String name;

    private String email;

    private String mobileNumber;
    private String address;

    private AccountDto accountsDto;

    private List<LoansDto> loansDto;

    private List<CardsDto> cardsDto;



}
