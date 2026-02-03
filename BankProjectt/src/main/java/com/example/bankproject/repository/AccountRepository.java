package com.example.bankproject.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bankproject.entity.Account;
import com.example.bankproject.entity.enums.AccountStatus;

public interface AccountRepository extends JpaRepository<Account, Long> {

    List<Account> findByStatus(AccountStatus status);
}
