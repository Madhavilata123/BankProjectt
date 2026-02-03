package com.example.bankproject.admin.customer.dto;

import com.example.bankproject.entity.enums.CustomerStatus;

public class UpdateCustomerStatusDTO {

    private CustomerStatus status;

    public UpdateCustomerStatusDTO() {}

    public CustomerStatus getStatus() {
        return status;
    }

    public void setStatus(CustomerStatus status) {
        this.status = status;
    }
}
