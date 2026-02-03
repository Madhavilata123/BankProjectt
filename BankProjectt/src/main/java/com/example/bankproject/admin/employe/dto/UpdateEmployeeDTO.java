package com.example.bankproject.admin.employe.dto;

public class UpdateEmployeeDTO {

    private String name;
    private String email;

    public UpdateEmployeeDTO() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
