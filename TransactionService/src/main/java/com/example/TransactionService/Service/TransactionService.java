package com.example.TransactionService.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TransactionService.Client.AccountClient;
import com.example.TransactionService.Client.FraudClient;
import com.example.TransactionService.DTO.CreditRequest;
import com.example.TransactionService.DTO.DebitRequest;
import com.example.TransactionService.DTO.FraudRequest;
import com.example.TransactionService.DTO.FraudResponse;
import com.example.TransactionService.DTO.TransferRequest;
import com.example.TransactionService.DTO.TransferResponse;
import com.example.TransactionService.Enum.TransactionStatus;
import com.example.TransactionService.Model.BankTransaction;
import com.example.TransactionService.Model.IdempotencyRecord;
import com.example.TransactionService.Repository.IdempotencyRepository;
import com.example.TransactionService.Repository.TransactionRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private IdempotencyRepository idempotencyRepository;

    @Autowired
    private AccountClient accountClient;

    @Autowired
    private FraudClient fraudClient;

    public TransferResponse transfer( String idempotencyKey, TransferRequest request){
        // Checking duplicate transaction
        Optional<IdempotencyRecord> existing = idempotencyRepository.findByIdempotencyKey(idempotencyKey);

        if(existing.isPresent()){
            return new TransferResponse(existing.get().getTransactionId(),"SUCCESS","Duplicate request prevented");
        }

        BankTransaction transaction = new BankTransaction();
        transaction.setSourceAccountId(request.getSourceAccountId());
        transaction.setDestinationAccountId(request.getDestinationAccountId());
        transaction.setAmount(request.getAmount());
        transaction.setStatus(TransactionStatus.PENDING);
        transaction.setCreatedAt(LocalDateTime.now());
        transaction = transactionRepository.save(transaction);

        FraudRequest fraudRequest =new FraudRequest();

        fraudRequest.setSourceAccountId(request.getSourceAccountId());
        fraudRequest.setDestinationAccountId(request.getDestinationAccountId());
        fraudRequest.setAmount(request.getAmount());
        FraudResponse fraudResponse =fraudClient.validate(fraudRequest);
        if("REJECTED".equals(fraudResponse.getStatus())){
            transaction.setStatus(TransactionStatus.FAILED);
            transactionRepository.save(transaction);
            return new TransferResponse(
                    transaction.getTransactionId(),
                    "FAILED",
                    "Fraud detected"
            );
        }

        if("SERVICE_UNAVAILABLE".equals(fraudResponse.getStatus())){

            if(request.getAmount().compareTo(new BigDecimal("5000")) > 0){

                transaction.setStatus(TransactionStatus.FAILED);
                transactionRepository.save(transaction);

                return new TransferResponse(transaction.getTransactionId(),
                        "FAILED",
                        "Fraud service unavailable. High value transaction blocked."
                );
            }
            // System.out.println("Graceful degradation activated");
        }

        DebitRequest debitRequest = new DebitRequest();
        debitRequest.setAccountId(request.getSourceAccountId());
        debitRequest.setAmount(request.getAmount());
        debitRequest.setTransactionId(transaction.getTransactionId().toString());
        accountClient.debit(debitRequest);


        CreditRequest creditRequest = new CreditRequest();
        creditRequest.setAccountId(request.getDestinationAccountId());
        creditRequest.setAmount(request.getAmount());
        creditRequest.setTransactionId(transaction.getTransactionId().toString());
        accountClient.credit(creditRequest);

        transaction.setStatus(TransactionStatus.SUCCESS);
        transactionRepository.save(transaction);

        // Save Idempotency Record 

        IdempotencyRecord record = new IdempotencyRecord();
        record.setIdempotencyKey(idempotencyKey);
        record.setTransactionId(transaction.getTransactionId());
        idempotencyRepository.save(record);

        return new TransferResponse(
                transaction.getTransactionId(),
                "SUCCESS",
                "Transfer completed"
        );
    }
}