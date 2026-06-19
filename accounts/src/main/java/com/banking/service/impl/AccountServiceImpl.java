package com.banking.service.impl;

import com.banking.constant.AccountConstant;
import com.banking.dto.AccountDto;
import com.banking.dto.CustomerDto;
import com.banking.entity.Accounts;
import com.banking.entity.Customers;
import com.banking.exception.CustomerAlreadyExistsException;
import com.banking.exception.ResourceNotFoundException;
import com.banking.mapper.AccountMapper;
import com.banking.mapper.CustomerMapper;
import com.banking.repository.AccountRepository;
import com.banking.repository.CustomerRepository;
import com.banking.service.AccountService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    @Override
    @Transactional
    public void createAccount(CustomerDto customerDto) {

        Customers customer = CustomerMapper.mapToCustomers(customerDto, new Customers());

        Optional<Customers> customers =
                customerRepository.findByMobile(customerDto.getMobile());

        if (customers.isPresent()) {

            throw new CustomerAlreadyExistsException(
                    "Customer already exists with given mobile number "
                            + customerDto.getMobile()
            );
        }

        Customers saveCustomer = customerRepository.save(customer);
        accountRepository.save(createNewAccount(saveCustomer));
    }

    private Accounts createNewAccount(Customers customers) {

        Accounts newAccount = new Accounts();

        newAccount.setCustomerId(customers.getCustomerId());

        long randomAccount =
                1000000000L + (long) (Math.random() * 9000000000L);

        newAccount.setAccountNumber(randomAccount);
        newAccount.setAccountType(AccountConstant.SAVING);
        newAccount.setBranchAddress(AccountConstant.ADDRESS);

        return newAccount;
    }

    @Override
    public boolean updateAccount(CustomerDto customerDto) {

        boolean isUpdated = false;

        AccountDto accountDto = customerDto.getAccountDto();

        if (accountDto != null) {

            Accounts accounts = accountRepository
                    .findById(accountDto.getAccountNumber())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Account",
                                    "AccountNumber",
                                    accountDto.getAccountNumber().toString()
                            )
                    );

            AccountMapper.mapToAccounts(accountDto, accounts);
            accountRepository.save(accounts);

            Customers customers = customerRepository
                    .findById(accounts.getCustomerId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Customers",
                                    "Customer ID",
                                    accounts.getCustomerId().toString()
                            )
                    );

            CustomerMapper.mapToCustomers(customerDto, customers);
            customerRepository.save(customers);

            isUpdated = true;
        }

        return isUpdated;
    }

    @Override
    public CustomerDto fetchAccount(String mobileNumber) {

        Customers customers = customerRepository
                .findByMobile(mobileNumber)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer",
                                "MobileNumber",
                                mobileNumber
                        )
                );

        Accounts accounts = accountRepository
                .findByCustomerId(customers.getCustomerId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Account",
                                "customerId",
                                customers.getCustomerId().toString()
                        )
                );

        CustomerDto customerDto =
                CustomerMapper.mapToCustomerDto(customers, new CustomerDto());

        customerDto.setAccountDto(
                AccountMapper.mapToAccountsDto(accounts, new AccountDto())
        );

        return customerDto;
    }

    @Override
    public boolean deleteAccount(String mobileNumber) {

        Customers customers = customerRepository
                .findByMobile(mobileNumber)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer",
                                "MobileNumber",
                                mobileNumber
                        )
                );

        accountRepository.deleteByCustomerId(customers.getCustomerId());
        customerRepository.deleteById(customers.getCustomerId());

        return true;
    }
}