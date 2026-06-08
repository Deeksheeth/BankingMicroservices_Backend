package com.example.TransactionService.Client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.example.TransactionService.DTO.CreditRequest;
import com.example.TransactionService.DTO.DebitRequest;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AccountClient {

    @Autowired
    private RestTemplate restTemplate;

    private static final String ACCOUNT_SERVICE = "http://localhost:8061";

    public void debit(DebitRequest request){
        restTemplate.postForObject(ACCOUNT_SERVICE + "/accounts/v1/debit",
                request,String.class);
    }

    public void credit(CreditRequest request){
        restTemplate.postForObject(ACCOUNT_SERVICE + "/accounts/v1/credit",
                request,String.class);
    }
}