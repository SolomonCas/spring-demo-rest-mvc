package com.springproject.springdemorestmvc.mappers;

import com.springproject.springdemorestmvc.entities.Customer;
import com.springproject.springdemorestmvc.model.CustomerDTO;
import org.mapstruct.Mapper;

@Mapper
public interface CustomerMapper {
    Customer customerDtoToCustomer(CustomerDTO customerDTO);
    CustomerDTO customerToCustomerDto(Customer customer);
}
