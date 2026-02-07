package com.banking.service;

import com.banking.dto.AccountDto;
import com.banking.dto.CustomerDto;

public interface AccountService {

    void  createAccount(CustomerDto customerDto);
    boolean updateAccount(CustomerDto accountDto);
    CustomerDto fetchAccount(String mobileNumber);
    boolean deleteAccount(String mobileNumber);

}
