package com.bank.loans.controller;

import com.bank.loans.constants.LoansConstants;
import com.bank.loans.dto.CreateLoanDto;
import com.bank.loans.dto.LoansContactInfoDto;
import com.bank.loans.dto.LoansDto;
import com.bank.loans.dto.ResponseDto;
import com.bank.loans.service.LoansService;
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
@RequestMapping("/api/loans")
@Validated
public class LoansController {
    @Autowired
    private LoansService loansService;

    @Value("${build.version}")
    private String buildVersion;

    @Autowired
    private LoansContactInfoDto loansContactInfoDto;

    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createLoan(@Valid@RequestBody CreateLoanDto createLoanDto){
        loansService.createLoan(createLoanDto);
        return new ResponseEntity<>(new ResponseDto(LoansConstants.STATUS_201, LoansConstants.MESSAGE_201),HttpStatus.CREATED);
    }

    @GetMapping("/fetch")
    public ResponseEntity<LoansDto> getLoanDetailsByLoanNumber(@RequestParam String loanNumber) {
        LoansDto loansDto=loansService.getLoanByLoanNumber(loanNumber);
        return new ResponseEntity<>(loansDto,HttpStatus.OK);
    }


    @GetMapping("/fetch/mobile")
    public ResponseEntity<List<LoansDto>> getLoanDetailsByMobileNumber(@RequestParam
                                                               @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                                                               String mobileNumber) {
        List<LoansDto> loansDto = loansService.getLoansByMobile(mobileNumber);
        return new ResponseEntity<>(loansDto,HttpStatus.OK);
    }

    @PutMapping("/close")
    public ResponseEntity<String> closeLoan(@RequestParam String loanNumber) {
        loansService.closeLoan(loanNumber);
        return new ResponseEntity<>("Loan closed successfully!",HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteLoanDetails(@RequestParam String loanNumber) {
        boolean isDeleted = loansService.deleteLoan(loanNumber);
        if(isDeleted) {
            return new ResponseEntity<>(new ResponseDto(LoansConstants.STATUS_200, LoansConstants.MESSAGE_200),HttpStatus.OK);
        }else{
            return new ResponseEntity<>(new ResponseDto(LoansConstants.STATUS_404, LoansConstants.MESSAGE_404),HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/fetchDuePayment")
    public ResponseEntity<List<LoansDto>> getDueLoansOnDay(@RequestParam int day){
        List<LoansDto> loansDtos=loansService.getLoansByDueDate(day);
        return new ResponseEntity<>(loansDtos,HttpStatus.OK);
    }

    @PostMapping("/payEmi")
    public ResponseEntity<ResponseDto> payEmi(@RequestParam String loanNumber){
        loansService.emiProcessing(loanNumber);
        return  new ResponseEntity<>(new ResponseDto("200","Emi Payed Successfully"),HttpStatus.OK);
    }

    @GetMapping("/build-info")
    public ResponseEntity<String> getBuildInfo() {
        return new ResponseEntity<>(buildVersion,HttpStatus.OK);
    }

    @GetMapping("/contact-info")
    public ResponseEntity<LoansContactInfoDto> getContactInfo() {
        return new ResponseEntity<>(loansContactInfoDto,HttpStatus.OK);
    }

}
