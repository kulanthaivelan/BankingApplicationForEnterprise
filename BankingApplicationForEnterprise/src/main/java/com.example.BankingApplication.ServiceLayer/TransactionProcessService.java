package com.example.BankingApplication.ServiceLayer;

import com.example.BankingApplication.DTO.DepositRequest;
import com.example.BankingApplication.DTO.TransactionProcessRequest;
import com.example.BankingApplication.DTO.TransferRequest;
import com.example.BankingApplication.DTO.WithdrawRequest;
import com.example.BankingApplication.Entity.TransactionProcess;

public interface TransactionProcessService {

TransactionProcess depositAmount(DepositRequest request);

TransactionProcess withDrawAmount(WithdrawRequest request);

TransactionProcess transferAmount(TransferRequest request);

}
