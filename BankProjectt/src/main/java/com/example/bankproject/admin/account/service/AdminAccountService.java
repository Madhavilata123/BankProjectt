package com.example.bankproject.admin.account.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.bankproject.admin.account.dto.AccountResponseDTO;
import com.example.bankproject.entity.Account;
import com.example.bankproject.entity.enums.AccountStatus;
import com.example.bankproject.repository.AccountRepository;

@Service
public class AdminAccountService {

    private final AccountRepository accountRepository;

    public AdminAccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    // VIEW ALL ACCOUNTS
    public List<AccountResponseDTO> getAllAccounts() {
        return accountRepository.findAll()
                .stream()
                .map(acc -> {
                    AccountResponseDTO dto = new AccountResponseDTO();
                    dto.setAccountId(acc.getId());
                    dto.setCustomerId(acc.getCustomer().getId());
                    dto.setType(acc.getType());
                    dto.setBalance(acc.getBalance());
                    dto.setStatus(acc.getStatus());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    // FREEZE / UNFREEZE
    public Account updateAccountStatus(Long accountId, AccountStatus status) {
        Account acc = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        acc.setStatus(status);

        return accountRepository.save(acc);
    }
}
