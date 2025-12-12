package com.bank.loans.mapper;

import com.bank.loans.dto.LoansDto;
import com.bank.loans.entity.Loans;

public class LoansMapper {

    public static LoansDto mapToLoansDto(Loans loans) {
        LoansDto loansDto=new LoansDto();
        loansDto.setLoanNumber(loans.getLoanNumber());
        loansDto.setMobileNumber(loans.getMobileNumber());
        loansDto.setLoanType(loans.getLoanType());
        loansDto.setTotalLoan(loans.getTotalLoan());
        loansDto.setAmountPaid(loans.getAmountPaid());
        loansDto.setOutstandingAmount(loans.getOutstandingAmount());
        loansDto.setInterestRate(loans.getInterestRate());
        loansDto.setIssueDate(loans.getIssueDate());
        loansDto.setDueDate(loans.getDueDate());
        loansDto.setMonthlyEmiAmount(loans.getMonthlyEmiAmount());
        loansDto.setYears(loans.getYears());
        loansDto.setActive(loans.isActive());
        loansDto.setAccountNumber(loans.getAccountNumber());
        loansDto.setCustomerName(loans.getCustomerName());
        loansDto.setEmiDay(loans.getEmiDay());
        loansDto.setEmail(loans.getEmail());
        return loansDto;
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
