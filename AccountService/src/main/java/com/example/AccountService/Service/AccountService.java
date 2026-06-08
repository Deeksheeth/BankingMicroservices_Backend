package com.example.AccountService.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.AccountService.DTO.AccountRequest;
import com.example.AccountService.DTO.AccountResponse;
import com.example.AccountService.DTO.AccountResponsev2;
import com.example.AccountService.DTO.CreditRequest;
import com.example.AccountService.DTO.DebitRequest;
import com.example.AccountService.DTO.TransactionHistoryResponse;
import com.example.AccountService.Exception.AccountNotFoundException;
import com.example.AccountService.Exception.InsufficientBalanceException;
import com.example.AccountService.Model.Account;
import com.example.AccountService.Model.TransactionHistory;
import com.example.AccountService.Repository.AccountRepo;
import com.example.AccountService.Repository.TransactionHistoryRepo;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AccountService {

    private final AccountRepo accountRepository;
    private final TransactionHistoryRepo transactionHistoryRepository;
    // private final ConcurrentTransactionException concurrentTransactionException = new ConcurrentTransactionException("Account is being modified by another transaction. Please retry.");

    public AccountResponse createAccount(AccountRequest request) {

        Account account = new Account();
        account.setCustomerName(request.getCustomerName());
        account.setAccountNumber(generateAccountNumber());
        account.setBalance(BigDecimal.ZERO);
        account.setStatus("ACTIVE");
        account.setCreatedAt(LocalDateTime.now());

        Account savedAccount = accountRepository.save(account);

        AccountResponse response = new AccountResponse();
        response.setAccountId(savedAccount.getAccountId());
        response.setCustomerName(savedAccount.getCustomerName());
        response.setAccountNumber(savedAccount.getAccountNumber());
        response.setBalance(savedAccount.getBalance());

        return response;
    }

    public AccountResponse getAccount(Long accountId){

        Account account = accountRepository.findById(accountId).orElseThrow(() ->
                        new AccountNotFoundException("Account not found"));
        AccountResponse response = new AccountResponse();
        response.setAccountId(account.getAccountId());
        response.setCustomerName(account.getCustomerName());
        response.setAccountNumber(account.getAccountNumber());
        response.setBalance(account.getBalance());
        return response;
    }

    @Transactional
    public void debit(DebitRequest request){
        Account account = accountRepository.findById(request.getAccountId()).orElseThrow(() ->
                new AccountNotFoundException("Account not found"));

        if(account.getBalance().compareTo(request.getAmount()) < 0){
            throw new InsufficientBalanceException("Insufficient balance");
        }
        if(request.getAmount().compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        // else{
        //     account.setBalance(account.getBalance().subtract(request.getAmount()));
        //     accountRepository.save(account);
        //     saveTransactionHistory(account.getAccountId(),request.getTransactionId(),"DEBIT",request.getAmount());
        // }
        // try {
        //     Thread.sleep(3000);
        // } catch (InterruptedException e) {
        //     Thread.currentThread().interrupt();
        // }

        account.setBalance(account.getBalance().subtract(request.getAmount()));
        accountRepository.saveAndFlush(account);
        // try {
        //     accountRepository.save(account);
        // } catch (ObjectOptimisticLockingFailureException ex){
        //     throw new ConcurrentTransactionException(
        //     "Account is being modified by another transaction. Please retry.");
        // }

        saveTransactionHistory( account.getAccountId(), request.getTransactionId(),
            "DEBIT", request.getAmount());

    }

     @Transactional
    public void credit(CreditRequest request) {

        Account account = accountRepository.findById(request.getAccountId())
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        if (request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        // try {
        //     Thread.sleep(3000);
        // } catch (InterruptedException e) {
        //     Thread.currentThread().interrupt();
        // }

        account.setBalance(account.getBalance().add(request.getAmount()));
        accountRepository.saveAndFlush(account);
        // try {
        //     accountRepository.save(account);
        // } catch (ObjectOptimisticLockingFailureException ex) {
        //     throw new ConcurrentTransactionException(
        //             "Account is being modified by another transaction. Please retry."
        //     );
        // }
        

        saveTransactionHistory( account.getAccountId(),request.getTransactionId(),
                "CREDIT",
                request.getAmount()
        );
    }

     private void saveTransactionHistory(Long accountId,String transactionId,String type,BigDecimal amount){

        TransactionHistory history = new TransactionHistory();
        history.setAccountId(accountId);
        history.setTransactionId(transactionId);
        history.setType(type);
        history.setAmount(amount);
        history.setTimestamp(LocalDateTime.now());
        transactionHistoryRepository.save(history);
    }


    private String generateAccountNumber() {
        return "ACC" + System.currentTimeMillis();
    }

    public AccountResponsev2 getAccountV2(Long id){   
        Account account = accountRepository.findById(id).orElseThrow(() ->
                        new AccountNotFoundException("Account not found"));

        AccountResponsev2 response = new AccountResponsev2();

        response.setAccountId(account.getAccountId());
        response.setCustomerName(account.getCustomerName());
        response.setAccountNumber(account.getAccountNumber());
        response.setBalance(account.getBalance());
        response.setStatus(account.getStatus());
        response.setCreatedAt(account.getCreatedAt());

        return response;
    }

    public List<TransactionHistoryResponse> getTransactionHistory(Long accountId){

        List<TransactionHistory> transactions = transactionHistoryRepository.findByAccountId(accountId);
        return transactions.stream().map(t -> {
            TransactionHistoryResponse response = new TransactionHistoryResponse();
            response.setTransactionId(t.getTransactionId());
            response.setType(t.getType());
            response.setAmount(t.getAmount());
            response.setTimestamp(t.getTimestamp());
            return response;
        }).toList();
    }
}

