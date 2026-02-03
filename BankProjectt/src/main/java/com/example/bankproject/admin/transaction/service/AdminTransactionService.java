package com.example.bankproject.admin.transaction.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.bankproject.admin.transaction.dto.TransactionFilterDTO;
import com.example.bankproject.entity.Transaction;
import com.example.bankproject.repository.TransactionRepository;

@Service
public class AdminTransactionService {

    private final TransactionRepository transactionRepository;

    public AdminTransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<Transaction> filterTransactions(TransactionFilterDTO dto) {

        LocalDateTime from = dto.getFromDate() != null ? dto.getFromDate().atStartOfDay() : LocalDate.MIN.atStartOfDay();
        LocalDateTime to   = dto.getToDate() != null ? dto.getToDate().plusDays(1).atStartOfDay() : LocalDate.MAX.atStartOfDay();

        if (dto.getType() != null) {
            return transactionRepository.findByTypeAndTransactionDateBetween(
                    dto.getType(), from, to
            );
        }

        return transactionRepository.findByTransactionDateBetween(from, to);
    }
}
