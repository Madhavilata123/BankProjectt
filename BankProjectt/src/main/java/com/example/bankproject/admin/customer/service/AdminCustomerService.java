package com.example.bankproject.admin.customer.service;

import org.springframework.stereotype.Service;

import com.example.bankproject.admin.customer.dto.UpdateCustomerStatusDTO;
import com.example.bankproject.entity.Customer;
import com.example.bankproject.repository.CustomerRepository;

@Service
public class AdminCustomerService {

    private final CustomerRepository customerRepository;

    public AdminCustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer updateCustomerStatus(Long id, UpdateCustomerStatusDTO dto) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        customer.setStatus(dto.getStatus());

        return customerRepository.save(customer);
    }
}

