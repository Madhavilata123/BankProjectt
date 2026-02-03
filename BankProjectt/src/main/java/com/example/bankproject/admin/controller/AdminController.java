package com.example.bankproject.admin.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.bankproject.admin.account.dto.AccountResponseDTO;
import com.example.bankproject.admin.account.service.AdminAccountService;
import com.example.bankproject.admin.customer.dto.UpdateCustomerStatusDTO;
import com.example.bankproject.admin.customer.service.AdminCustomerService;
import com.example.bankproject.admin.employe.dto.CreateEmployeeDTO;
import com.example.bankproject.admin.employe.dto.UpdateEmployeeDTO;
import com.example.bankproject.admin.employe.dto.UpdateEmployeeStatusDTO;
import com.example.bankproject.admin.employe.service.AdminEmployeeService;
import com.example.bankproject.admin.report.dto.ReportSummaryDTO;
import com.example.bankproject.admin.report.service.AdminReportService;
import com.example.bankproject.admin.transaction.dto.TransactionFilterDTO;
import com.example.bankproject.admin.transaction.service.AdminTransactionService;
import com.example.bankproject.entity.Account;
import com.example.bankproject.entity.Customer;
import com.example.bankproject.entity.Transaction;
import com.example.bankproject.entity.User;
import com.example.bankproject.entity.enums.AccountStatus;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminEmployeeService adminEmployeeService;
    private final AdminCustomerService adminCustomerService;
    private final AdminAccountService adminAccountService;
    private final AdminTransactionService adminTransactionService;
    private final AdminReportService adminReportService;

    public AdminController(AdminEmployeeService adminEmployeeService,
                           AdminCustomerService adminCustomerService,
                           AdminAccountService adminAccountService,
                           AdminTransactionService adminTransactionService,
                           AdminReportService adminReportService) {
        this.adminEmployeeService = adminEmployeeService;
        this.adminCustomerService = adminCustomerService;
        this.adminAccountService = adminAccountService;
        this.adminTransactionService = adminTransactionService;
        this.adminReportService = adminReportService;
    }

    // Employees
    @PostMapping("/employees")
    public String createEmployee(@RequestBody CreateEmployeeDTO dto) {
        User employee = adminEmployeeService.createEmployee(dto);
        return "Employee created successfully with ID: " + employee.getId();
    }

    @PutMapping("/employees/{id}")
    public String updateEmployee(@PathVariable Long id, @RequestBody UpdateEmployeeDTO dto) {
        adminEmployeeService.updateEmployee(id, dto);
        return "Employee updated successfully";
    }

    @PatchMapping("/employees/{id}/status")
    public String updateEmployeeStatus(@PathVariable Long id,
                                       @RequestBody UpdateEmployeeStatusDTO dto) {
        adminEmployeeService.updateEmployeeStatus(id, dto);
        return "Employee status updated successfully";
    }

    // Customers
    @PatchMapping("/customers/{id}/status")
    public String updateCustomerStatus(@PathVariable Long id,
                                       @RequestBody UpdateCustomerStatusDTO dto) {
        Customer updated = adminCustomerService.updateCustomerStatus(id, dto);
        return "Customer status updated to " + updated.getStatus();
    }

    // Accounts
    @GetMapping("/accounts")
    public List<AccountResponseDTO> viewAllAccounts() {
        return adminAccountService.getAllAccounts();
    }

    @PatchMapping("/accounts/{id}/status")
    public String updateAccountStatus(@PathVariable Long id,
                                      @RequestParam AccountStatus status) {
        Account updated = adminAccountService.updateAccountStatus(id, status);
        return "Account status updated to: " + updated.getStatus();
    }

    // Transactions
    @PostMapping("/transactions/filter")
    public List<Transaction> filterTransactions(@RequestBody TransactionFilterDTO dto) {
        return adminTransactionService.filterTransactions(dto);
    }

    // Reports
    @GetMapping("/reports/summary")
    public ReportSummaryDTO getSummaryReport() {
        return adminReportService.getSummary();
    }
}