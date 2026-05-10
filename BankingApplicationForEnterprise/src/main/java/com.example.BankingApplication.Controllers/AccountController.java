package com.example.BankingApplication.Controllers;


import com.example.BankingApplication.DTO.CreateAccountRequest;
import com.example.BankingApplication.Entity.Account;
import com.example.BankingApplication.ServiceLayer.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    @Autowired
    private AccountService accountService;

    @PostMapping("/create")
    public Account createAccount(@RequestBody CreateAccountRequest request) {
        return accountService.createAccount(request);
    }

    @GetMapping
    public List<Account> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    @GetMapping("/{id}")  // Fixed: /{id} instead of /id
    public Account getAccountById(@PathVariable("id") Long id) {  // Fixed: @PathVariable("id")
        return accountService.getAccountBYId(id);  // Fixed: method name casing
    }

    @PutMapping("/{id}")  // Fixed: /{id} instead of /id
    public Account updateAccount(@PathVariable("id") Long id, @RequestBody Account account) {
        return accountService.updateAccount(id, account);
    }

    @DeleteMapping("/{id}")  // Fixed: /{id} instead of /id
    public String deleteAccount(@PathVariable("id") Long id) {
        return accountService.deleteAccount(id);
    }

}

