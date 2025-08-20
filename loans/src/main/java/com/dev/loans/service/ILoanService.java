package com.dev.loans.service;

import com.dev.loans.dto.LoansDto;
import com.dev.loans.entity.Loans;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;

public interface ILoanService {
    void createLoan(@Valid @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits") String mobileNumber);

    LoansDto fetchLoan(@Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits") String mobileNumber);

    boolean deleteLoan(String mobileNumber);

    boolean updateLoan(@Valid LoansDto loanDto);
}
