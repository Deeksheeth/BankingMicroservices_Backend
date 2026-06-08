package com.example.AccountService.Controller.v1;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.AccountService.DTO.AccountRequest;
import com.example.AccountService.DTO.AccountResponse;
import com.example.AccountService.DTO.CreditRequest;
import com.example.AccountService.DTO.DebitRequest;
import com.example.AccountService.Service.AccountService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/accounts/v1")
@RequiredArgsConstructor
public class AccountControllerv1 {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(@Valid @RequestBody AccountRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(accountService.createAccount(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> getAccount(@PathVariable Long id){
        return ResponseEntity.ok(accountService.getAccount(id));
    }

    @PostMapping("/debit")
    public ResponseEntity<String> debit(@RequestBody DebitRequest request){
        accountService.debit(request);
        return ResponseEntity.ok("Amount debited");
    }

    @PostMapping("/credit")
    public ResponseEntity<String> credit(@RequestBody CreditRequest request){
        accountService.credit(request);
        return ResponseEntity.ok("Amount credited");
    }
}
