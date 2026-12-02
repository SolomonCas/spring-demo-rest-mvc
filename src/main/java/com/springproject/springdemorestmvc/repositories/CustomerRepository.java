package com.springproject.springdemorestmvc.repositories;

import com.springproject.springdemorestmvc.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {
    List<Customer> id(UUID id);
}
