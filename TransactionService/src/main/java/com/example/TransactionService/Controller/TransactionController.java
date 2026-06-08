package com.example.TransactionService.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.TransactionService.DTO.TransferResponse;
import com.example.TransactionService.DTO.TransferRequest;
import com.example.TransactionService.Service.TransactionService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/transactions")
// @RequiredArgsConstructor
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/transfer")
    public ResponseEntity<TransferResponse> transfer( @RequestHeader("Idempotency-Key") String idempotencyKey, @RequestBody TransferRequest request) {
        return ResponseEntity.ok( transactionService.transfer(idempotencyKey,request));
    }
}