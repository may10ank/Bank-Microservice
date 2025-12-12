package com.bank.loans.repository;

import com.bank.loans.entity.Loans;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LoansRepository extends JpaRepository<Loans, Long> {
    List<Loans> findByEmiDayLessThanEqualAndIsActiveTrue(int emiDay);
    Optional<Loans> findByLoanNumber(String loanNumber);
    List<Loans> findByMobileNumber(String mobileNumber);

}
