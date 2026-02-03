package com.example.bankproject.admin.transaction.dto;

import java.time.LocalDate;

import com.example.bankproject.entity.enums.TransactionType;

public class TransactionFilterDTO {

    private TransactionType type;
    private LocalDate fromDate;
    private LocalDate toDate;

    public TransactionFilterDTO() {}

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public LocalDate getFromDate() {
        return fromDate;
    }

    public void setFromDate(LocalDate fromDate) {
        this.fromDate = fromDate;
    }

    public LocalDate getToDate() {
        return toDate;
    }

    public void setToDate(LocalDate toDate) {
        this.toDate = toDate;
    }
}
