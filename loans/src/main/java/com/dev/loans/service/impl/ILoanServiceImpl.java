package com.dev.loans.service.impl;

import com.dev.loans.contants.LoansConstants;
import com.dev.loans.dto.LoansDto;
import com.dev.loans.entity.Loans;
import com.dev.loans.exception.LoanAlreadyExistsException;
import com.dev.loans.exception.ResourceNotFoundException;
import com.dev.loans.mapper.LoansMapper;
import com.dev.loans.repository.LoansRepository;
import com.dev.loans.service.ILoanService;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
public class ILoanServiceImpl implements ILoanService {
    private final LoansRepository loansRepository;

    public ILoanServiceImpl(LoansRepository loansRepository) {
        this.loansRepository = loansRepository;
    }


    public Loans createNewLoan(String mobileNumber)
    {
        Loans newLoan = new Loans();
        long randomLoanNumber = 100000000000L + new Random().nextInt(900000000);
        newLoan.setMobileNumber(mobileNumber);
        newLoan.setLoanNumber(Long.toString(randomLoanNumber));
        newLoan.setLoanType(LoansConstants.HOME_LOAN);
        newLoan.setTotalLoan(LoansConstants.NEW_LOAN_LIMIT);
        newLoan.setAmountPaid(0);
        newLoan.setOutstandingAmount(LoansConstants.NEW_LOAN_LIMIT);
        return newLoan;
    }

    @Override
    public void createLoan(String mobileNumber) {
        Optional<Loans> optionalLoans= Optional.ofNullable(loansRepository.findByMobileNumber(mobileNumber));
        if(optionalLoans.isPresent()){
            throw new LoanAlreadyExistsException("Loan already registered with given mobileNumber "+mobileNumber);
        }
        loansRepository.save(createNewLoan(mobileNumber));
    }

    @Override
    public LoansDto fetchLoan(String mobileNumber) {
        Loans loans= Optional.ofNullable(loansRepository.findByMobileNumber(mobileNumber)).orElseThrow(
                () -> new ResourceNotFoundException("Loan", "mobileNumber", mobileNumber)
        );

        return LoansMapper.mapToLoansDto(loans, new LoansDto());
    }

    @Override
    public boolean deleteLoan(String mobileNumber) {
        Loans loans= Optional.ofNullable(loansRepository.findByMobileNumber(mobileNumber)).orElseThrow(
                () -> new ResourceNotFoundException("Loan", "mobileNumber", mobileNumber)
        );
        loansRepository.deleteById(loans.getLoanId());
        return true;
    }

    @Override
    public boolean updateLoan(LoansDto loansDto) {
        Loans loans= Optional.ofNullable(loansRepository.findByMobileNumber(loansDto.getMobileNumber())).orElseThrow(
                () -> new ResourceNotFoundException("Loan", "mobileNumber", loansDto.getMobileNumber())
        );
        LoansMapper.mapToLoans(loansDto, loans);
        loansRepository.save(loans);
        return true;
    }
}
