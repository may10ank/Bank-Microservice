package com.bank.cards.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CardStatementTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String merchantName;
    private double amount;
    private LocalDateTime date;
    private String status;
    private String referenceId;
    @ManyToOne
    @JoinColumn(name = "statement_id")
    private CardStatement statement;
}
