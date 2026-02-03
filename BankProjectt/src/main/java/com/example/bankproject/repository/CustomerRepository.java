package com.example.bankproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bankproject.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}

