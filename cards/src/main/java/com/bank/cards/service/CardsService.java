package com.bank.cards.service;

import com.bank.cards.dto.*;
import com.bank.cards.entity.CardStatement;
import com.bank.cards.entity.CardStatementTransaction;
import com.bank.cards.repository.CardStatementRepository;
import com.bank.cards.repository.CardsRepository;
import com.bank.cards.constants.CardsConstants;
import com.bank.cards.entity.Cards;
import com.bank.cards.exception.ResourceNotFoundException;
import com.bank.cards.mapper.CardsMapper;
import com.bank.cards.service.client.AccountFeignClient;
import com.bank.cards.service.client.PaymentFeignClient;
import jakarta.transaction.Transactional;
import org.bouncycastle.pqc.crypto.util.PQCOtherInfoGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

import javax.smartcardio.Card;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class CardsService {
    @Autowired
    private CardsRepository cardsRepository;
    @Autowired
    private CardStatementRepository cardStatementRepository;
    @Autowired
    private PaymentFeignClient paymentFeignClient;
    @Autowired
    private AccountFeignClient accountFeignClient;
    @Autowired
    private StreamBridge streamBridge;

    public void createCard(CreateCardDto createCardDto) {
        Cards newCard = new Cards();
        long randomCardNumber = 1_0000_0000_0000_0000L +
                (long)(new Random().nextDouble() * 9_0000_0000_0000_0000L);
        newCard.setCustomerName(createCardDto.getCustomerName());
        newCard.setEmail(createCardDto.getEmail());
        newCard.setCardNumber(Long.toString(randomCardNumber));
        newCard.setMobileNumber(createCardDto.getMobileNumber());
        newCard.setCardType(CardsConstants.CREDIT_CARD);
        newCard.setTotalLimit(CardsConstants.NEW_CARD_LIMIT);
        newCard.setAmountUsed(0);
        newCard.setAvailableAmount(CardsConstants.NEW_CARD_LIMIT);
        newCard.setIssueDate(LocalDateTime.now().toLocalDate());
        newCard.setExpiryDate(newCard.getIssueDate().plusYears(7));
        int pin = 1000 + new Random().nextInt(9000);
        newCard.setPin(Integer.toString(pin));
        newCard.setEnabled(true);
        cardsRepository.save(newCard);
    }

    public CardsDto getCardByNumber(String cardNumber) {
        Cards cards=cardsRepository.findByCardNumber(cardNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Card", "CardNumber", cardNumber));
        return CardsMapper.mapToCardsDto(cards);
    }

    public List<CardsDto> getCardsByMobile(String mobileNumber) {
        List<Cards> cards=cardsRepository.findByMobileNumber(mobileNumber);
        return cards.stream().map(card->CardsMapper.mapToCardsDto(card)).collect(Collectors.toList());
    }


    public boolean updateCard(CardsDto cardsDto) {
        Cards cards = cardsRepository.findByCardNumber(cardsDto.getCardNumber()).orElseThrow(
                () -> new ResourceNotFoundException("Card", "CardNumber", cardsDto.getCardNumber()));
        CardsMapper.mapToCards(cardsDto, cards);
        cardsRepository.save(cards);
        return true;
    }

    public boolean deleteCard(String cardNumber) {
        Cards cards = cardsRepository.findByCardNumber(cardNumber).orElseThrow(
                () -> new ResourceNotFoundException("Card", "cardNumber", cardNumber)
        );
        cardsRepository.deleteById(cards.getCardId());
        return true;
    }

     public boolean changePin(PinChangeDto pinChangeDto){
        Cards cards=cardsRepository.findByCardNumber(pinChangeDto.getCardNumber()).orElseThrow(() -> new ResourceNotFoundException("Card", "CardNumber", pinChangeDto.getCardNumber()));
        if(pinChangeDto.getOldPin().equals(cards.getPin())){
            cards.setPin(pinChangeDto.getNewPin());
        }else{
            throw new RuntimeException("Please enter correct old pin");
        }
        cardsRepository.save(cards);
        return true;
     }

    public boolean changeLimit(LimitChangeDto limitChangeDto){
        Cards cards=cardsRepository.findByCardNumber(limitChangeDto.getCardNumber()).orElseThrow(() -> new ResourceNotFoundException("Card", "CardNumber", limitChangeDto.getCardNumber()));
        double used = cards.getAmountUsed();
        int newLimit= limitChangeDto.getNewlimit();
        double available = newLimit - used;
        cards.setTotalLimit(newLimit);
        cards.setAvailableAmount(available);
        cardsRepository.save(cards);
        return true;
    }

    public boolean disableCard(CardDisableDto cardDisableDto){
        Cards cards=cardsRepository.findByCardNumber(cardDisableDto.getCardNumber()).orElseThrow(() -> new ResourceNotFoundException("Card", "CardNumber", cardDisableDto.getCardNumber()));
        cards.setEnabled(cardDisableDto.isEnabled());
        cardsRepository.save(cards);
        return true;
    }

    public boolean updateCardLimit(UpdateCardLimitDto updateCardLimitDto){
        boolean isUpdated=false;
        Cards cards = cardsRepository.findByCardNumber(updateCardLimitDto.getCardNumber()).orElseThrow(
                () -> new ResourceNotFoundException("Account", "account", updateCardLimitDto.getCardNumber()));

        cards.setAmountUsed(cards.getAmountUsed()+updateCardLimitDto.getNewAmount());
        cards.setAvailableAmount(cards.getAvailableAmount()-updateCardLimitDto.getNewAmount());
        cardsRepository.save(cards);
        isUpdated=true;
        return isUpdated;
    }

    public boolean checkPin(CheckPinDto checkPinDto){
        boolean isCorrect=false;
        Cards cards = cardsRepository.findByCardNumber(checkPinDto.getCardNumber()).orElseThrow(
                () -> new ResourceNotFoundException("Account", "account", checkPinDto.getCardNumber()));
        if(cards.getPin().equals(checkPinDto.getPin())){
            isCorrect=true;
        }
        return isCorrect;
    }

    public CardStatement generateMonthlyStatement(String cardNumber,int month, int year) {
        if (cardStatementRepository.findByCardNumberAndMonthAndYear(cardNumber, month, year).isPresent()) {
            throw new RuntimeException("Statement already generated for " + month);
        }
        List<TransactionDetailsDto> transactions = paymentFeignClient.getTransactionByMonth(cardNumber, month, year);

        if (transactions.isEmpty()) {
            throw new RuntimeException("No transactions found for previous month");
        }
        double total=transactions.stream().mapToDouble(TransactionDetailsDto::getAmount).sum();
        Cards cards= cardsRepository.findByCardNumber(cardNumber).orElseThrow(() -> new RuntimeException("Card not found"));
        CardStatement statement = new CardStatement();
        statement.setCardNumber(cardNumber);
        statement.setMonth(month);
        statement.setYear(year);
        statement.setGeneratedDate(LocalDate.now());
        statement.setTotalSpent(total);
        statement.setPaymentDate(null);
        List<CardStatementTransaction> transactionList =transactions.stream().map(transaction->CardsMapper.mapToCardStatementTransaction(transaction,statement)).collect(Collectors.toList());
        statement.setTransactions(transactionList);
        streamBridge.send("sendCardStatement-out-0",new CardStatementGenerationDto(cardNumber,cards.getCustomerName(), cards.getEmail(), statement.getMonth(), statement.getYear(), statement.getTotalSpent()));
        return cardStatementRepository.save(statement);
    }

    public List<CardStatement> getStatementByCard(String cardNumber){
        return cardStatementRepository.findByCardNumber(cardNumber);
    }

    public CardStatement getCardStatementByMonth(String cardNumber,int month,int year){
        return cardStatementRepository.findByCardNumberAndMonthAndYear(cardNumber,month,year).orElseThrow(()->new RuntimeException("Statement not found for given month"));
    }

    @Transactional
    public CardStatement cardBillPayment(CardBillPaymentDto cardBillPaymentDto) {
        CardStatement cardStatement = cardStatementRepository.findById(cardBillPaymentDto.getStatementId()).orElseThrow(() -> new ResourceNotFoundException("Account", "account", String.valueOf(cardBillPaymentDto.getStatementId())));
        if (cardStatement.isPaid()) {
            throw new RuntimeException("Bill is already paid for this statement");
        }
        AccountDto accountDto = accountFeignClient.fetchAccountDetails(cardBillPaymentDto.getAccountNumber()).getBody();
        if (accountDto.getBalance() < cardStatement.getTotalSpent()) {
            throw new RuntimeException("Insufficient Balance");
        }
        Cards cards = cardsRepository.findByCardNumber(cardStatement.getCardNumber()).orElseThrow(
                () -> new ResourceNotFoundException("Account", "account", cardStatement.getCardNumber()));
        try {
            double newBalance = accountDto.getBalance() - cardStatement.getTotalSpent();
            accountFeignClient.updateBalance(new UpdateAccountBalanceDto(accountDto.getAccountNumber(), newBalance));
            cards.setAmountUsed(cards.getAmountUsed() - cardStatement.getTotalSpent());
            cards.setAvailableAmount(cards.getAvailableAmount() + cardStatement.getTotalSpent());
            cardStatement.setPaid(true);
            cardStatement.setPaymentDate(LocalDate.now());
            cardStatementRepository.save(cardStatement);
            cardsRepository.save(cards);
            streamBridge.send("sendCardBillPayment-out-0",new CardBillPaymentEmailDto(cardStatement.getCardNumber(), cards.getCustomerName(), cards.getEmail(), cardStatement.getMonth(), cardStatement.getYear(), cardStatement.getTotalSpent(),LocalDate.now()));
            streamBridge.send("sendDebitedAmount-out-0",new AmountDebitCreditDto(cards.getCustomerName(), cards.getEmail(), "",cardStatement.getTotalSpent(), String.valueOf(accountDto.getAccountNumber()), "", ""));
        } catch (Exception e) {
            accountFeignClient.updateBalance(new UpdateAccountBalanceDto(accountDto.getAccountNumber(), accountDto.getBalance()));
            cards.setAmountUsed(cards.getAmountUsed());
            cards.setAvailableAmount(cards.getAvailableAmount());
            cardStatement.setPaid(false);
            cardStatement.setPaymentDate(null);
            cardStatementRepository.save(cardStatement);
            cardsRepository.save(cards);
            throw new RuntimeException("Payment couldn't be completed,Please try again after sometime");
        }

        return cardStatement;
    }
}
