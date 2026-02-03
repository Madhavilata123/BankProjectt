package com.example.bankproject.admin.employe.dto;

import com.example.bankproject.entity.enums.UserStatus;

public class UpdateEmployeeStatusDTO {

    private UserStatus status;

    public UpdateEmployeeStatusDTO() {}

    public UserStatus getStatus() {
        return status;
    }

    public void setStatus(UserStatus status) {
        this.status = status;
    }
}
