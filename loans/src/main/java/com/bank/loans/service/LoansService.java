package com.bank.loans.service;

import com.bank.loans.dto.*;
import com.bank.loans.entity.Loans;
import com.bank.loans.exception.ResourceNotFoundException;
import com.bank.loans.mapper.LoansMapper;
import com.bank.loans.repository.LoansRepository;
import com.bank.loans.service.client.AccountFeignClient;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class LoansService {
    @Autowired
    private LoansRepository loansRepository;
    @Autowired
    private AccountFeignClient accountFeignClient;

    public void createLoan(CreateLoanDto createLoanDto){
        Loans loan = new Loans();
        long LoanNumber = 100000000000L + new Random().nextInt(900000000);
        loan.setLoanNumber(Long.toString(LoanNumber));
        loan.setMobileNumber(createLoanDto.getMobileNumber());
        loan.setLoanType(createLoanDto.getLoanType());
        loan.setTotalLoan(createLoanDto.getTotalLoan());
        loan.setAmountPaid(0.0);
        loan.setOutstandingAmount(Math.round(monthlyEmiAmount(createLoanDto.getTotalLoan(),createLoanDto.getInterestRate(),createLoanDto.getYears()) * createLoanDto.getYears() *12));
        loan.setInterestRate(createLoanDto.getInterestRate());
        loan.setMonthlyEmiAmount(Math.round(monthlyEmiAmount(createLoanDto.getTotalLoan(),createLoanDto.getInterestRate(),createLoanDto.getYears())));
        loan.setIssueDate(LocalDate.now());
        loan.setDueDate(LocalDate.now().plusYears(createLoanDto.getYears()));
        loan.setYears(createLoanDto.getYears());
        loan.setEmiDay(LocalDate.now().getDayOfMonth());
        loan.setActive(true);
        ResponseEntity<CustomerDto> getCustomer=accountFeignClient.fetchAccountDetailsByMobile(createLoanDto.getMobileNumber());
        CustomerDto customerDto=getCustomer.getBody();
        if(customerDto!=null){
            loan.setAccountNumber(String.valueOf(customerDto.getAccountDto().getAccountNumber()));
            loan.setCustomerName(customerDto.getName());
            loan.setEmail(customerDto.getEmail());
        }
        loansRepository.save(loan);
    }

    private double monthlyEmiAmount(double amount,double interestRate,int years){
        double monthlyRate = interestRate / 12 / 100;
        int months = years * 12;
        return (amount * monthlyRate * Math.pow(1 + monthlyRate, months)) /
                (Math.pow(1 + monthlyRate, months) - 1);
    }


    public LoansDto getLoanByLoanNumber(String loanNumber) {
        Loans loans = loansRepository.findByLoanNumber(loanNumber).orElseThrow(
                () -> new ResourceNotFoundException("Loan", "loanNumber", loanNumber)
        );
        return LoansMapper.mapToLoansDto(loans);
    }

    public List<LoansDto> getLoansByMobile(String mobileNumber) {
        return loansRepository.findByMobileNumber(mobileNumber).stream().map(LoansMapper::mapToLoansDto).collect(Collectors.toList());
    }


    public void closeLoan(String loanNumber) {
        Loans loan = loansRepository.findByLoanNumber(loanNumber)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
        loan.setActive(false);
        loansRepository.save(loan);
    }

    public boolean deleteLoan(String loanNumber) {
        Loans loans = loansRepository.findByLoanNumber(loanNumber).orElseThrow(
                () -> new ResourceNotFoundException("Loan", "loanNumber", loanNumber)
        );
        loansRepository.deleteById(loans.getLoanId());
        return true;
    }

    public List<LoansDto> getLoansByDueDate(int emiDay){
    List<Loans> loans=loansRepository.findByEmiDayLessThanEqualAndIsActiveTrue(emiDay);
    return loans.stream().map(LoansMapper::mapToLoansDto).collect(Collectors.toList());
    }

    public void emiProcessing(String loanNumber){
        Loans loans=loansRepository.findByLoanNumber(loanNumber).orElseThrow(()->new ResourceNotFoundException("Loan","loanNumber",loanNumber));
        loans.setAmountPaid(loans.getMonthlyEmiAmount()+loans.getAmountPaid());
        loans.setOutstandingAmount(loans.getOutstandingAmount()-loans.getMonthlyEmiAmount());
        if(loans.getOutstandingAmount()<=0){
            loans.setActive(false);
        }
        loansRepository.save(loans);
    }
}
