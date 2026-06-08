package com.example.TransactionService.DTO;

import lombok.Data;

@Data
public class FraudResponse {

    private Integer fraudScore;

    private String status;

    private String message;
}