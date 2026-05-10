package com.example.BankingApplication.ServiceLayer;

import com.example.BankingApplication.DTO.CreateAccountRequest;
import com.example.BankingApplication.Entity.Account;
import org.hibernate.validator.constraints.EAN;

import java.util.List;

public interface AccountService {

Account createAccount(CreateAccountRequest request);
List<Account> getAllAccounts();
Account getAccountBYId(Long id);
Account updateAccount(Long id,Account account);
String deleteAccount(Long id);
}
