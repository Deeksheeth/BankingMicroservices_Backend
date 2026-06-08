package com.example.TransactionService.Client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.example.TransactionService.DTO.FraudRequest;
import com.example.TransactionService.DTO.FraudResponse;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class FraudClient {

    @Autowired
    private RestTemplate restTemplate;

    private static final String FRAUD_SERVICE = "http://localhost:8063";


    @Retryable(retryFor = Exception.class, maxAttempts = 3,backoff = @Backoff(delay = 2000))
    @CircuitBreaker(name = "fraudService",fallbackMethod = "fraudFallback")
    public FraudResponse validate(FraudRequest request){
         System.out.println("Calling Fraud Service at " + java.time.LocalDateTime.now());

        return restTemplate.postForObject(FRAUD_SERVICE + "/fraud/validate",
                request, FraudResponse.class);
    }

    @Recover
    public FraudResponse recover( Exception ex, FraudRequest request){

        System.out.println("All retry attempts failed");

        FraudResponse response = new FraudResponse();
        response.setFraudScore(-1);
        response.setStatus("SERVICE_UNAVAILABLE");
        response.setMessage("Fraud Service unavailable");

        return response;
    }

    public FraudResponse fraudFallback(FraudRequest request,Exception ex){
        FraudResponse response = new FraudResponse();
        response.setFraudScore(-1);
        response.setStatus("SERVICE_UNAVAILABLE");
        response.setMessage("Fraud Service unavailable");

        return response;
    }
}