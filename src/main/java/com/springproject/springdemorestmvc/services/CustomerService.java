package com.springproject.springdemorestmvc.services;

import com.springproject.springdemorestmvc.model.CustomerDTO;

import java.util.List;
import java.util.UUID;

public interface CustomerService {
    List<CustomerDTO> listCustomers();
    CustomerDTO getCustomerById(UUID uuid);

    CustomerDTO saveNewCustomer(CustomerDTO customerDTO);

    void updateCustomerById(UUID id, CustomerDTO customerDTO);

    void deleteCustomerById(UUID id);

    void patchCustomerById(UUID id, CustomerDTO customerDTO);
}
