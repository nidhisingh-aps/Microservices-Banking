package com.banking.mapper;

import com.banking.dto.CustomerDto;
import com.banking.entity.Customers;

public class CustomerMapper {

    public static CustomerDto mapToCustomerDto(Customers customers, CustomerDto customerDto){

        customerDto.setName(customers.getName());
        customerDto.setEmail(customers.getEmail());
        customerDto.setMobile(customers.getMobile());
        return customerDto;
    }

    public static Customers mapToCustomers(CustomerDto customerDto,Customers customers){

        customers.setName(customerDto.getName());
        customers.setEmail(customerDto.getEmail());
        customers.setMobile(customerDto.getMobile());
        return customers;
    }

    private CustomerMapper() {
    }
}
