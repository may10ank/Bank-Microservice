package com.bank.accounts.service;

import com.bank.accounts.dto.AccountCreationDto;
import com.bank.accounts.dto.AccountDto;
import com.bank.accounts.dto.CustomerDto;
import com.bank.accounts.dto.UpdateAccountBalanceDto;
import com.bank.accounts.exception.CustomerAlreadyExistsException;
import com.bank.accounts.exception.ResourceNotFoundException;
import com.bank.accounts.mapper.AccountsMapper;
import com.bank.accounts.mapper.CustomerMapper;
import com.bank.accounts.model.Account;
import com.bank.accounts.model.Customer;
import com.bank.accounts.repository.AccountRepository;
import com.bank.accounts.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
public class AccountService {
    @Autowired
    AccountRepository accountsRepository;
    @Autowired
    CustomerRepository customerRepository;
    @Autowired
    StreamBridge streamBridge;

    public void createAccount(CustomerDto customerDto) {
        Customer customer = CustomerMapper.mapToCustomer(customerDto, new Customer());
        Optional<Customer> optionalCustomer = customerRepository.findByMobileNumber(customerDto.getMobileNumber());
        if(optionalCustomer.isPresent()) {
            throw new CustomerAlreadyExistsException("Customer already registered with given mobileNumber "
                    +customerDto.getMobileNumber());
        }
        Customer savedCustomer = customerRepository.save(customer);
        Account account=createNewAccount(savedCustomer);
        accountsRepository.save(account);
        streamBridge.send("sendAccountCreation-out-0",new AccountCreationDto(String.valueOf(account.getAccountNumber()),savedCustomer.getName(), savedCustomer.getMobileNumber(), savedCustomer.getEmail()));
    }

    private Account createNewAccount(Customer customer) {
        Account newAccount = new Account();
        newAccount.setCustomer(customer);
        long randomAccNumber = 1000000000L + new Random().nextInt(900000000);
        newAccount.setAccountNumber(randomAccNumber);
        newAccount.setAccountType("Savings");
        newAccount.setBranchAddress("123 Main Street, New York");
        newAccount.setBalance(10000);
        return newAccount;
    }

    public CustomerDto fetchAccount(String mobileNumber) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Customer", "mobileNumber", mobileNumber)
        );
        Account accounts = accountsRepository.findByCustomerId(customer.getId()).orElseThrow(
                () -> new ResourceNotFoundException("Account", "customerId", customer.getId().toString())
        );
        CustomerDto customerDto = CustomerMapper.mapToCustomerDto(customer, new CustomerDto());
        customerDto.setAccountDto(AccountsMapper.mapToAccountsDto(accounts, new AccountDto()));
        return customerDto;
    }

    public Account fetchAllAccountAccountNumber(Long accountNumber) {
        Account accounts = accountsRepository.findByAccountNumber(accountNumber).orElseThrow(
                () -> new ResourceNotFoundException("Account", "account", Long.toString(accountNumber))
        );
        return accounts;
    }


    public AccountDto fetchAccountByAccountNumber(Long accountNumber) {
        Account accounts = accountsRepository.findByAccountNumber(accountNumber).orElseThrow(
                () -> new ResourceNotFoundException("Account", "account", Long.toString(accountNumber))
        );
        AccountDto accountDto = AccountsMapper.mapToAccountsDto(accounts, new AccountDto());
        return accountDto;
    }


    public boolean updateAccount(CustomerDto customerDto) {
        boolean isUpdated = false;
        AccountDto accountsDto = customerDto.getAccountDto();
        if(accountsDto !=null ){
            Account accounts = accountsRepository.findByAccountNumber(accountsDto.getAccountNumber()).orElseThrow(
                    () -> new ResourceNotFoundException("Account", "AccountNumber", accountsDto.getAccountNumber().toString())
            );
            AccountsMapper.mapToAccounts(accountsDto, accounts);
            accounts = accountsRepository.save(accounts);

            Long customerId = accounts.getCustomer().getId();
            Customer customer = customerRepository.findById(customerId).orElseThrow(
                    () -> new ResourceNotFoundException("Customer", "CustomerID", customerId.toString())
            );
            CustomerMapper.mapToCustomer(customerDto,customer);
            customerRepository.save(customer);
            isUpdated = true;
        }
        return  isUpdated;
    }

    public boolean deleteAccount(String mobileNumber) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Customer", "mobileNumber", mobileNumber)
        );
        accountsRepository.deleteByCustomerId(customer.getId());
        customerRepository.deleteById(customer.getId());
        return true;
    }

    public boolean updateBalance(UpdateAccountBalanceDto updateAccountBalanceDto){
        boolean isUpdated=false;
        Account accounts = accountsRepository.findByAccountNumber(updateAccountBalanceDto.getAccountNumber()).orElseThrow(
                () -> new ResourceNotFoundException("Account", "account", Long.toString(updateAccountBalanceDto.getAccountNumber()))
        );
        accounts.setBalance(updateAccountBalanceDto.getNewBalance());
        accountsRepository.save(accounts);
        isUpdated=true;
        return isUpdated;
    }

}
