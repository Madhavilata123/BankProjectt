package com.example.bankproject.admin.report.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.bankproject.admin.report.dto.ReportSummaryDTO;
import com.example.bankproject.repository.AccountRepository;
import com.example.bankproject.repository.CustomerRepository;
import com.example.bankproject.repository.TransactionRepository;

@Service
public class AdminReportService {

    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public AdminReportService(CustomerRepository customerRepository,
                              AccountRepository accountRepository,
                              TransactionRepository transactionRepository) {

        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    public ReportSummaryDTO getSummary() {

        long totalCustomers = customerRepository.count();
        long totalAccounts = accountRepository.count();

        double totalBalance = accountRepository.findAll()
                .stream()
                .mapToDouble(acc -> acc.getBalance().doubleValue())
                .sum();

        long transactionsToday = transactionRepository
                .findByTransactionDateBetween(
                        LocalDateTime.now().toLocalDate().atStartOfDay(),
                        LocalDateTime.now()
                )
                .size();

        ReportSummaryDTO dto = new ReportSummaryDTO();
        dto.setTotalCustomers(totalCustomers);
        dto.setTotalAccounts(totalAccounts);
        dto.setTotalBalance(totalBalance);
        dto.setTransactionsToday(transactionsToday);

        return dto;
    }
}
