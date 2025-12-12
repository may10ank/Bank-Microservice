package com.bank.accounts.mapper;

import com.bank.accounts.dto.AccountDto;
import com.bank.accounts.model.Account;

public class AccountsMapper {
    public static AccountDto mapToAccountsDto(Account accounts, AccountDto accountsDto) {
        accountsDto.setAccountNumber(accounts.getAccountNumber());
        accountsDto.setAccountType(accounts.getAccountType());
        accountsDto.setBranchAddress(accounts.getBranchAddress());
        accountsDto.setBalance(accounts.getBalance());
        return accountsDto;
    }

    public static Account mapToAccounts(AccountDto accountsDto, Account accounts) {
        accounts.setAccountType(accountsDto.getAccountType());
        if(accountsDto.getBranchAddress()!=null) {
            accounts.setBranchAddress(accountsDto.getBranchAddress());
        }
        accounts.setBalance(accounts.getBalance()+accountsDto.getBalance());
        return accounts;
    }

}
