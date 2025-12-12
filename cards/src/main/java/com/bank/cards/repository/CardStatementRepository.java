package com.bank.cards.repository;

import com.bank.cards.entity.CardStatement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CardStatementRepository extends JpaRepository<CardStatement,Integer> {
    List<CardStatement> findByCardNumber(String cardNumber);
    Optional<CardStatement> findByCardNumberAndMonthAndYear(String cardNumber,int month,int year);
}
