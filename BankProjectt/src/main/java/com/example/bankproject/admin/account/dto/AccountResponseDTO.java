package com.example.bankproject.admin.account.dto;

import java.math.BigDecimal;

import com.example.bankproject.entity.enums.AccountStatus;

public class AccountResponseDTO {

    private Long accountId;
    private Long customerId;
    private String type;
    private BigDecimal balance;
    private AccountStatus status;

    public AccountResponseDTO() {}

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }
}
