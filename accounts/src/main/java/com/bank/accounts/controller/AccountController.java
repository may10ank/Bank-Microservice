package com.bank.accounts.controller;

import com.bank.accounts.dto.*;
import com.bank.accounts.model.Account;
import com.bank.accounts.service.AccountService;
import io.github.resilience4j.retry.annotation.Retry;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/account")
public class AccountController {
    @Autowired
    AccountService accountService;
    @Value("${build.version}")
    private String buildVersion;
    @Autowired
    private AccountsContactInfoDto accountsContactInfoDto;

    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody CustomerDto customerDto) {
        accountService.createAccount(customerDto);
        return new ResponseEntity<>(new ResponseDto("201","Account created successfully"),HttpStatus.CREATED);
    }

    @GetMapping("/fetch")
    public ResponseEntity<AccountDto> fetchAccountDetails(@RequestParam  String accountNumber) {
        AccountDto accountDto = accountService.fetchAccountByAccountNumber(Long.valueOf(accountNumber));
        return new ResponseEntity<>(accountDto,HttpStatus.OK);
    }

    @GetMapping("/fetch/accountNumber")
    public ResponseEntity<Account> fetchAllAccountDetails(@RequestParam
                                                          String accountNumber) {
        Account accountDto = accountService.fetchAllAccountAccountNumber(Long.valueOf(accountNumber));
        return new ResponseEntity<>(accountDto,HttpStatus.OK);
    }


    @GetMapping("/fetch/mobile")
    public ResponseEntity<CustomerDto> fetchAccountDetailsByMobile(@RequestParam
                                                           @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                                                           String mobileNumber) {
        CustomerDto customerDto = accountService.fetchAccount(mobileNumber);
        return new ResponseEntity<>(customerDto,HttpStatus.OK);
    }

    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateAccountDetails(@Valid @RequestBody CustomerDto customerDto) {
        boolean isUpdated = accountService.updateAccount(customerDto);
        if(isUpdated) {
            return new ResponseEntity<>(new ResponseDto("200","Request processed successfully"),HttpStatus.OK);
        }else{
            return new ResponseEntity<>(new ResponseDto("417","Update failed. Please try again after sometime"),HttpStatus.EXPECTATION_FAILED);
        }
    }

    @PutMapping("/updateBalance")
    public ResponseEntity<ResponseDto> updateBalance(@Valid @RequestBody UpdateAccountBalanceDto updateAccountBalanceDto) {
        boolean isUpdated = accountService.updateBalance(updateAccountBalanceDto);
        if(isUpdated) {
            return new ResponseEntity<>(new ResponseDto("200","Request processed successfully"),HttpStatus.OK);
        }else{
            return new ResponseEntity<>(new ResponseDto("500","Update failed. Please try again after sometime"),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteAccountDetails(@RequestParam
                                                            @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                                                            String mobileNumber) {
        boolean isDeleted = accountService.deleteAccount(mobileNumber);
        if(isDeleted) {
            return new ResponseEntity<>(new ResponseDto("200","Request processed successfully"),HttpStatus.OK);
        }else{
            return new ResponseEntity<>(new ResponseDto("417","Delete failed. Please try again after sometime"),HttpStatus.EXPECTATION_FAILED);
        }
    }


    @GetMapping("/build-info")
    public ResponseEntity<String> getBuildInfo() {
        return new ResponseEntity<>(buildVersion,HttpStatus.OK);
    }

    @GetMapping("/contact-info")
    public ResponseEntity<AccountsContactInfoDto> getContactInfo() {
        return new ResponseEntity<>(accountsContactInfoDto,HttpStatus.OK);
    }

}
