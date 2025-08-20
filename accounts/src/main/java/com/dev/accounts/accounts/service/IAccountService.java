package com.dev.accounts.accounts.service;

import com.dev.accounts.accounts.DTO.CustomerDto;
import org.springframework.web.bind.annotation.RequestParam;

public interface IAccountService {
    void createAccount(CustomerDto customerDTO);
    CustomerDto fetchAccount(@RequestParam String mobileNumber);
    boolean updateAccount(CustomerDto customerDTO);
    boolean deleteAccount(@RequestParam String mobileNumber);
}
