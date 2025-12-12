package com.bank.payment.service.client;

import com.bank.payment.dto.CardsDto;
import com.bank.payment.dto.CheckPinDto;
import com.bank.payment.dto.ResponseDto;
import com.bank.payment.dto.UpdateCardLimitDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class CardsFallback implements CardsFeignClient{
    @Override
    public ResponseEntity<CardsDto> getCardByNumber(String cardNumber) {
        return new ResponseEntity<>(new CardsDto(), HttpStatus.SERVICE_UNAVAILABLE);
    }

    @Override
    public ResponseEntity<ResponseDto> updateCardLimit(UpdateCardLimitDto updateCardLimitDto) {
        return new ResponseEntity<>(new ResponseDto("503","Service is unavailable please try again after sometime"), HttpStatus.SERVICE_UNAVAILABLE);
    }

    @Override
    public boolean checkPin(CheckPinDto checkPinDto) {
        return false;
    }
}
