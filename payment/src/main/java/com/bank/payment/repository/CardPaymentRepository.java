package com.bank.payment.repository;

import com.bank.payment.dto.TransactionDetailsDto;
import com.bank.payment.entity.CardPayment;
import org.springframework.amqp.support.converter.Jackson2JavaTypeMapper;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CardPaymentRepository extends JpaRepository<CardPayment,Integer> {
    List<CardPayment> findByCardNumberAndPaymentDateBetweenAndStatus(String cardNumber,LocalDateTime start,LocalDateTime end,String status);
}
