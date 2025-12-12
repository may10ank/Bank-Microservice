package com.bank.cards.controller;

import com.bank.cards.dto.*;
import com.bank.cards.entity.CardStatement;
import com.bank.cards.service.CardsService;
import com.bank.cards.constants.CardsConstants;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.smartcardio.Card;
import java.util.List;
import java.util.concurrent.Callable;

@RestController
@RequestMapping(path = "/api/card")
@Validated
public class CardsController {
    @Autowired
    private CardsService cardsService;

    @Value("${build.version}")
    private String buildVersion;

    @Autowired
    private CardsContactInfoDto cardsContactInfoDto;

    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createCard(@Valid @RequestParam CreateCardDto createCardDto) {
        cardsService.createCard(createCardDto);
        return new ResponseEntity<>(new ResponseDto(CardsConstants.STATUS_201, CardsConstants.MESSAGE_201),HttpStatus.CREATED);
    }

    @GetMapping("/fetch")
    public ResponseEntity<CardsDto> getCardByNumber(@RequestParam String cardNumber) {
        CardsDto cards=cardsService.getCardByNumber(cardNumber);
        return new ResponseEntity<>(cards,HttpStatus.OK);
    }

    @GetMapping("/fetch/mobile")
    public ResponseEntity<List<CardsDto>> getCardsByMobile(@RequestParam@Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                                                            String mobileNumber) {
        List<CardsDto> cards=cardsService.getCardsByMobile(mobileNumber);
        return new ResponseEntity<>(cards,HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteCardDetails(@RequestParam String cardNumber) {
        boolean isDeleted = cardsService.deleteCard(cardNumber);
        if(isDeleted) {
            return new ResponseEntity<>(new ResponseDto(CardsConstants.STATUS_200, CardsConstants.MESSAGE_200),HttpStatus.OK);
        }else{
            return new ResponseEntity<>(new ResponseDto(CardsConstants.STATUS_404, CardsConstants.MESSAGE_404_DELETE),HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/changePin")
    public ResponseEntity<ResponseDto> changePin(@RequestBody PinChangeDto pinChangeDto){
        boolean isChanged=cardsService.changePin(pinChangeDto);
        if(isChanged) {
            return new ResponseEntity<>(new ResponseDto(CardsConstants.STATUS_200, CardsConstants.MESSAGE_201_P), HttpStatus.OK);
        }else{
            return new ResponseEntity<>(new ResponseDto(CardsConstants.STATUS_500, CardsConstants.MESSAGE_500_CHANGEPIN), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/changeLimit")
    public ResponseEntity<ResponseDto> changeTotalLimit(@RequestBody LimitChangeDto limitChangeDto){
        boolean isChanged=cardsService.changeLimit(limitChangeDto);
        if(isChanged) {
        return new ResponseEntity<>(new ResponseDto(CardsConstants.STATUS_200, CardsConstants.MESSAGE_201_L),HttpStatus.OK);
        }else{
            return new ResponseEntity<>(new ResponseDto(CardsConstants.STATUS_500, CardsConstants.MESSAGE_500_CHANGELIMIT), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/disable")
    public ResponseEntity<ResponseDto> disableCard(@RequestBody CardDisableDto cardDisableDto){
        boolean isDisabled=cardsService.disableCard(cardDisableDto);
        if(isDisabled){
        return new ResponseEntity<>(new ResponseDto(CardsConstants.STATUS_201, CardsConstants.MESSAGE_201_D),HttpStatus.OK);
        }else{
            return new ResponseEntity<>(new ResponseDto(CardsConstants.STATUS_500, CardsConstants.MESSAGE_500_DISABLED), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/updateCardLimit")
    public ResponseEntity<ResponseDto> updateBalance(@Valid @RequestBody UpdateCardLimitDto updateCardLimitDto) {
        boolean isUpdated = cardsService.updateCardLimit(updateCardLimitDto);
        if(isUpdated) {
            return new ResponseEntity<>(new ResponseDto("200","Request processed successfully"),HttpStatus.OK);
        }else{
            return new ResponseEntity<>(new ResponseDto("500","Update failed. Please try again after sometime"),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/checkPin")
    public boolean checkPin(@RequestBody CheckPinDto checkPinDto){
        boolean isCorrect=cardsService.checkPin(checkPinDto);
        return isCorrect;
    }


    @GetMapping("/build-info")
    public ResponseEntity<String> getBuildInfo() {
        return new ResponseEntity<>(buildVersion,HttpStatus.OK);
    }
    @GetMapping("/contact-info")
    public ResponseEntity<CardsContactInfoDto> getContactInfo() {
        return new ResponseEntity<>(cardsContactInfoDto,HttpStatus.OK);
    }

    @PostMapping("/generateStatement")
    public ResponseEntity<CardStatement> generateStatement(@RequestParam String cardNumber,@RequestParam int month,@RequestParam int year) {
        CardStatement cardStatement=cardsService.generateMonthlyStatement(cardNumber,month,year);
        return new ResponseEntity<>(cardStatement,HttpStatus.OK);
    }

    @GetMapping("getAllStatement/{cardNumber}")
    public ResponseEntity<List<CardStatement>> getStatements(@PathVariable String cardNumber) {
        List<CardStatement> statements= cardsService.getStatementByCard(cardNumber);
        return new ResponseEntity<>(statements,HttpStatus.OK);
    }

    @GetMapping("/statementByMonth")
    public ResponseEntity<CardStatement> getStatementByMonth(@RequestParam String cardNumber,@RequestParam int month,@RequestParam int year){
        CardStatement cardStatement=cardsService.getCardStatementByMonth(cardNumber,month,year);
        return new ResponseEntity<>(cardStatement,HttpStatus.OK);
    }

    @PostMapping("/payBill")
    public ResponseEntity<CardStatement> payCardBill(@Valid@RequestBody CardBillPaymentDto cardBillPaymentDto){
         CardStatement cardStatement=cardsService.cardBillPayment(cardBillPaymentDto);
        return new ResponseEntity<>(cardStatement,HttpStatus.OK);
    }
}
