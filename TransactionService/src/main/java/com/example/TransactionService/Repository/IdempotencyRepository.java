package com.example.TransactionService.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.TransactionService.Model.IdempotencyRecord;

public interface IdempotencyRepository extends JpaRepository<IdempotencyRecord,Long>{

    Optional<IdempotencyRecord> findByIdempotencyKey(String key);
}