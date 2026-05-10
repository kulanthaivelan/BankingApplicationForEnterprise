package com.example.BankingApplication.ServiceLayer;

import com.example.BankingApplication.DTO.CreateAccountRequest;
import com.example.BankingApplication.Entity.Account;
import com.example.BankingApplication.Entity.User;
import com.example.BankingApplication.Repositories.AccountRepository;
import com.example.BankingApplication.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AccountServuceImplement implements AccountService{
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AuditService auditService;
    @Override
    public Account createAccount(CreateAccountRequest request) {
        Optional<User> userOptional = userRepository.findById(request.getUserId());

        if (!userOptional.isPresent()) {
            throw new RuntimeException("User not found");
        }

        User user = userOptional.get();

        Account account = new Account();
        account.setAccountNumber(UUID.randomUUID().toString());
        account.setBalance(request.getInitialBalance());
        account.setStatus("ACTIVE");

        // ✅ existing
        account.setAccountType(request.getAccountType());

        // ✅ ADD THESE (based on DTO)
        account.setDailyLimit(request.getDailyLimit());
        account.setMonthlyLimit(request.getMonthlyLimit());

        account.setOverDraftEnabled(
                request.getOverdraftEnabled() != null ? request.getOverdraftEnabled() : false
        );

        account.setOverDraftLimit(
                request.getOverdraftLimit() != null ? request.getOverdraftLimit() : 0.0
        );
        //Minimum Balance Logic
        if(request.getAccountType().equalsIgnoreCase("SAVINGS")){
            account.setMinimumBalance(10000.00);
        }
        else if(request.getAccountType().equalsIgnoreCase("CURRENT")){
            if(request.isMetroCity()){
                account.setMinimumBalance(10000.00);
            }
            else{
                account.setMinimumBalance(5000.00);
            }
        }
        //Exemption(user has userType)
        if(user.getUserType().equals("SENIOR_CITIZEN") || user.getUserType().equals("STUDENT")){
            account.setPenaltyExempt(true);
        }
        account.setUser(user);
        Account savedLog=accountRepository.save(account);
        auditService.log("CREATE_ACCOUNT",user.getEmail(),"ACCOUNT",savedLog.getId(),null,savedLog.toString(),"SUCCESS");
        return savedLog;
    }
    @Override
    public List<Account> getAllAccounts() {
       return accountRepository.findAll();
    }

    @Override
    public Account getAccountBYId(Long id) {
       Optional<Account> account=accountRepository.findById(id);
       if(!account.isPresent()){
           throw new RuntimeException("Account not found");
       }
       return account.get();
    }

    public Account updateAccount(Long id, Account updatedAccount) {

        Optional<Account> accountOptional = accountRepository.findById(id);

        if (!accountOptional.isPresent()) {
            throw new RuntimeException("Account not found");
        }

        Account account = accountOptional.get();

        account.setAccountType(updatedAccount.getAccountType());
        String oldValue=account.toString();
        account.setBalance(updatedAccount.getBalance());
        account.setStatus(updatedAccount.getStatus());

        Account UpdatedAccount=accountRepository.save(account);
        auditService.log("UPDATE_ACCOUNT",account.getUser().getEmail(),"ACCOUNT", account.getId(),oldValue,updatedAccount.toString(),"SUCCESS");
//        return accountRepository.save(account);
        return updatedAccount;
    }
    @Override
    public String deleteAccount(Long id) {
        Optional<Account> accountOptional=accountRepository.findById(id);
        if(!accountOptional.isPresent()){
            return "Account not Found";
        }
        accountRepository.deleteById(id);
        auditService.log("DELETE ACCOUNT",accountOptional.get().getUser().getEmail(),"ACCOUNT",id,accountOptional.get().toString(),null,"SUCCESS");
        return "Account deleted Successfully";

    }

}
