package com.dev.loans.repository;

import com.dev.loans.entity.Loans;
import jakarta.validation.constraints.Pattern;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoansRepository extends JpaRepository<Loans, Long> {
    Loans findByMobileNumber(String mobileNumber);

    Loans findByLoanNumber(@Pattern(regexp="(^$|[0-9]{12})",message = "LoanNumber must be 12 digits") String loanNumber);
}
