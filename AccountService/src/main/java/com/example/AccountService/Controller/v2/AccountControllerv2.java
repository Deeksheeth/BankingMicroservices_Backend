package com.example.AccountService.Controller.v2;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.AccountService.DTO.AccountResponsev2;
import com.example.AccountService.DTO.TransactionHistoryResponse;
import com.example.AccountService.Service.AccountService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/accounts/v2")
@RequiredArgsConstructor
public class AccountControllerv2 {

    private final AccountService accountService;

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponsev2> getAccount(@PathVariable Long id){
        return ResponseEntity.ok(accountService.getAccountV2(id));
    }

    @GetMapping("/{id}/transactions")
    public ResponseEntity<List<TransactionHistoryResponse>> getTransactionHistory(@PathVariable Long id){
        return ResponseEntity.ok(accountService.getTransactionHistory(id));
    }
}
