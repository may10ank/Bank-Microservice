package com.bank.payment.service.client;

import com.bank.payment.dto.LoansDto;
import com.bank.payment.dto.ResponseDto;
import io.netty.handler.codec.http.HttpScheme;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class LoansFallback implements LoansFeignClient{
    @Override
    public ResponseEntity<List<LoansDto>> getDueLoansOnDay(int day) {
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.SERVICE_UNAVAILABLE);
    }

    @Override
    public ResponseEntity<ResponseDto> payEmi(String loanNumber) {
        return new ResponseEntity<>(new ResponseDto("503","Service is unavailable please try again after sometime"),HttpStatus.SERVICE_UNAVAILABLE);
    }
}
