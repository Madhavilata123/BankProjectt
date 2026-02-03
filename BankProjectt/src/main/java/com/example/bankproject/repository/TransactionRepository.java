package com.example.bankproject.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bankproject.entity.Transaction;
import com.example.bankproject.entity.enums.TransactionType;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByType(TransactionType type);

    List<Transaction> findByTransactionDateBetween(LocalDateTime from, LocalDateTime to);

    List<Transaction> findByTypeAndTransactionDateBetween(
            TransactionType type,
            LocalDateTime from,
            LocalDateTime to
    );
}