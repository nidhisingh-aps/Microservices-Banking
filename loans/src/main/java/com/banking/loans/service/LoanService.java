package com.banking.loans.service;

import com.banking.loans.dto.LoanDto;

public interface LoanService {

    void CreateLoan(String mobileNumber);
    LoanDto fetchLoan(String mobileNumber);
    boolean updateLoan(LoanDto loanDto);
    boolean deleteLoan(String mobileNumber);
}
