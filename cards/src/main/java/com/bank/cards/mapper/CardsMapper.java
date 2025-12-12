package com.bank.cards.mapper;

import com.bank.cards.dto.CardsDto;
import com.bank.cards.dto.TransactionDetailsDto;
import com.bank.cards.entity.CardStatement;
import com.bank.cards.entity.CardStatementTransaction;
import com.bank.cards.entity.Cards;

public class CardsMapper {

    public static CardsDto mapToCardsDto(Cards cards) {
        CardsDto cardsDto=new CardsDto();
        cardsDto.setCardNumber(cards.getCardNumber());
        cardsDto.setCardType(cards.getCardType());
        cardsDto.setMobileNumber(cards.getMobileNumber());
        cardsDto.setTotalLimit(cards.getTotalLimit());
        cardsDto.setAvailableAmount(cards.getAvailableAmount());
        cardsDto.setAmountUsed(cards.getAmountUsed());
        cardsDto.setEnabled(cards.isEnabled());
        cardsDto.setExpiryDate(cards.getExpiryDate());
        cardsDto.setCustomerName(cards.getCustomerName());
        cardsDto.setEmail(cards.getEmail());
        return cardsDto;
    }

    public static Cards mapToCards(CardsDto cardsDto, Cards cards) {
        cards.setCardNumber(cardsDto.getCardNumber());
        cards.setCardType(cardsDto.getCardType());
        cards.setMobileNumber(cardsDto.getMobileNumber());
        cards.setTotalLimit(cardsDto.getTotalLimit());
        cards.setAvailableAmount(cardsDto.getAvailableAmount());
        cards.setAmountUsed(cardsDto.getAmountUsed());
        cards.setCustomerName(cardsDto.getCustomerName());
        cards.setEmail(cardsDto.getEmail());
        return cards;
    }

    public static CardStatementTransaction mapToCardStatementTransaction(TransactionDetailsDto transactionDetailsDto, CardStatement cardStatement){
        CardStatementTransaction cardStatementTransaction=new CardStatementTransaction();
        cardStatementTransaction.setMerchantName(transactionDetailsDto.getMerchantName());
        cardStatementTransaction.setStatus(transactionDetailsDto.getStatus());
        cardStatementTransaction.setAmount(transactionDetailsDto.getAmount());
        cardStatementTransaction.setDate(transactionDetailsDto.getTime());
        cardStatementTransaction.setReferenceId(transactionDetailsDto.getReferenceId());
        cardStatementTransaction.setStatement(cardStatement);
        return cardStatementTransaction;
    }
}
