package com.example.BankingApplication.ServiceLayer;

import com.example.BankingApplication.DTO.DepositRequest;
import com.example.BankingApplication.DTO.TransactionProcessRequest;
import com.example.BankingApplication.DTO.TransferRequest;
import com.example.BankingApplication.DTO.WithdrawRequest;
import com.example.BankingApplication.Entity.*;
import com.example.BankingApplication.Repositories.AccountRepository;
import com.example.BankingApplication.Repositories.TransactionProcessRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
public class TransactionProcessServiceImplementation implements TransactionProcessService{
    @Autowired
    private AccountRepository accountRepository;
@Autowired
    private TransactionProcessRepository transactionRepository;
    @Autowired
    private AuditService auditService;

    @Transactional
    @Override
    public TransactionProcess depositAmount(DepositRequest request) {
        Account account=accountRepository.findById(request.getAccountId()).orElseThrow(()->new RuntimeException("Account not found"));
        account.setBalance(account.getBalance()+request.getAmount());
        TransactionProcess transactionDeposit=new TransactionProcess();
        transactionDeposit.setAmount(request.getAmount());
        transactionDeposit.setTransactiontype(TransactionType.DEPOSIT);
        transactionDeposit.setTimeStamp(LocalDateTime.now());
        transactionDeposit.setStatus(TransactionStatusEnum.SUCCESS);
        transactionDeposit.setSourceAccount(account);
        accountRepository.save(account);
        TransactionProcess savedTransaction=transactionRepository.save(transactionDeposit);
        double oldBalanceAmount=account.getBalance()-request.getAmount();
        auditService.log("DEPOSIT",account.getUser().getEmail(),"ACCOUNT",account.getId(),"Balance: "+oldBalanceAmount,"Balance: "+account.getBalance(),"SUCCESS");
//        return transactionRepository.save(transactionDeposit);
        return savedTransaction;
    }
    @Transactional
    @Override
    public TransactionProcess withDrawAmount(WithdrawRequest request) {
        Account account=accountRepository.findById(request.getAccountId()).orElseThrow(()->new RuntimeException("Account not found"));
        validateDailyLimit(account, request.getAmount());

// ✅ Overdraft logic
        double availableBalance = account.getBalance();

        if (account.isOverDraftEnabled()) {
            availableBalance += account.getOverDraftLimit();
        }

        if (availableBalance < request.getAmount()) {
            throw new RuntimeException("Insufficient balance (including overdraft)");
        }
        account.setBalance(account.getBalance()-request.getAmount());
        TransactionProcess withdrawTransaction=new TransactionProcess();
        withdrawTransaction.setAmount(request.getAmount());
        withdrawTransaction.setTransactiontype(TransactionType.WITHDRAW);
        withdrawTransaction.setTimeStamp(LocalDateTime.now());
        withdrawTransaction.setStatus(TransactionStatusEnum.SUCCESS);
        withdrawTransaction.setSourceAccount(account);
        accountRepository.save(account);
        auditService.log("WITHDRAW",account.getUser().getEmail(),"ACCOUNT",account.getId(),"Balance: " +(account.getBalance()+ request.getAmount()),"Balance: "+account.getBalance(),"SUCCESS");
        return transactionRepository.save(withdrawTransaction);
    }
    @Transactional
    @Override
    public TransactionProcess transferAmount(TransferRequest request) {
        Account source=accountRepository.findById(request.getSourceAccountId()).orElseThrow(()->new RuntimeException("source account not found"));
        Account destination=accountRepository.findById(request.getDestinationAccountId()).orElseThrow(()->new RuntimeException("Destination account not found"));
//        validateDailyLimit(source, request.getAmount());

// ✅ Overdraft logic
        double availableBalance = source.getBalance();

        if (source.isOverDraftEnabled()) {
            availableBalance += source.getOverDraftLimit();
        }

        if (availableBalance < request.getAmount()) {
            throw new RuntimeException("Insufficient balance (including overdraft)");
        }

        source.setBalance(source.getBalance()- request.getAmount());
        destination.setBalance(destination.getBalance()+request.getAmount());

        TransactionProcess TransferAccounts=new TransactionProcess();
        TransferAccounts.setAmount(request.getAmount());
        TransferAccounts.setTimeStamp(LocalDateTime.now());
        TransferAccounts.setStatus(TransactionStatusEnum.SUCCESS);
        TransferAccounts.setSourceAccount(source);
        TransferAccounts.setTransactiontype(TransactionType.DEPOSIT);
        TransferAccounts.setDestinationAccount(destination);
        accountRepository.save(source);
        accountRepository.save(destination);
        auditService.log("TRANSFERPROCESS",source.getUser().getEmail(),"ACCOUNT",source.getId(),"Transferred: " +request.getAmount(),"To Account: " +destination.getId(),"SUCCESS");
        return transactionRepository.save(TransferAccounts);
    }


    private void validateDailyLimit(Account account,double amount) {
        LocalDateTime startOfDay = LocalDate.now().atStartOfDay();
        LocalDateTime endOfDay = LocalDate.now().atTime(23, 59, 59);
        Double totalToday = transactionRepository.getTotalTransactionAmount(account.getId(), startOfDay, endOfDay);
        if (account.getDailyLimit() != null &&
                totalToday + amount > account.getDailyLimit()) {
            throw new RuntimeException("Daily Transaction limit Exceeded");
        }

    }
    public void applyPenalty(Account account,double amount){
        double gstAmount=amount*0.18;
        double totalPenalty=amount+gstAmount;
        account.setBalance(account.getBalance()-totalPenalty);
        TransactionProcess transactionOne=new TransactionProcess();
        transactionOne.setAmount(totalPenalty);
        transactionOne.setTransactiontype(TransactionType.PENALTY);
        transactionOne.setTimeStamp(LocalDateTime.now());
        transactionOne.setStatus(TransactionStatusEnum.SUCCESS);
        transactionOne.setSourceAccount(account);
        transactionOne.setDestinationAccount(null);
        transactionRepository.save(transactionOne);
        auditService.log("PENALTY_APPLIED","SYSTEM","ACCOUNT", account.getId(), "Balance before penalty","Balance after penalty: " +account.getBalance(),"SUCCESS");
        accountRepository.save(account);

    }
}
