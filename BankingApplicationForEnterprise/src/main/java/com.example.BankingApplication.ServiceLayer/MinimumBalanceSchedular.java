package com.example.BankingApplication.ServiceLayer;

import com.example.BankingApplication.Entity.Account;
import com.example.BankingApplication.Repositories.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MinimumBalanceSchedular {
@Autowired
private AccountRepository accoutnRepository;
@Autowired
private PenaltyService penaltyService;

@Scheduled(cron="0 59 23 * * ?")
public void runDailyCheck(){
    List<Account> accounts=accoutnRepository.findAll();
    for(Account acc:accounts){
        penaltyService.processAmount(acc);
    }
}

}
