package com.example.BankingApplication.ServiceLayer;

import com.example.BankingApplication.Entity.Account;
import com.example.BankingApplication.Repositories.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class PenaltyService {

@Autowired
private AccountRepository accountRepo;
@Autowired
private TransactionProcessServiceImplementation transactionProcessService;


public void processAmount(Account account){
    if(account.isPenaltyExempt()){
        return;
    }
    double balance=account.getBalance();
    double minBalance=account.getMinimumBalance();
    if(balance<minBalance){
        if(account.getBelowMinSince()==null){
            account.setBelowMinSince(LocalDate.now());
            accountRepo.save(account);
            return;
        }
        long days= ChronoUnit.DAYS.between(account.getBelowMinSince(),LocalDate.now());
        applyRulesForPenalty(account,days);
    }
    else{
        account.setMinimumBalance(null);
        account.setFlagged(false);
        account.setStatus("ACTIVE");
        accountRepo.save(account);
    }
}

    private void applyRulesForPenalty(Account account, long days) {
        if(days<=30){
            System.out.println("Warning for account: "+account.getId());
        }
        else if(days<=60){
            transactionProcessService.applyPenalty(account,250);
        }
        else if(days<=90){
            transactionProcessService.applyPenalty(account,500);
        }
        else{
            convertToBasic(account);
        }
        accountRepo.save(account);
    }

    private void convertToBasic(Account account) {
        account.setStatus("BASIC_SAVINGS");
        account.setDailyLimit(5000.00);
        account.setOverDraftEnabled(false);


    }


}
