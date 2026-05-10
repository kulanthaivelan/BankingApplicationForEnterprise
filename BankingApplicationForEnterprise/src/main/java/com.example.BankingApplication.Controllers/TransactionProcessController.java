package com.example.BankingApplication.Controllers;

import com.example.BankingApplication.DTO.DepositRequest;
import com.example.BankingApplication.DTO.TransactionProcessRequest;
import com.example.BankingApplication.DTO.TransferRequest;
import com.example.BankingApplication.DTO.WithdrawRequest;
import com.example.BankingApplication.Entity.TransactionProcess;
import com.example.BankingApplication.ServiceLayer.TransactionProcessService;
import com.example.BankingApplication.ServiceLayer.TransactionProcessServiceImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transaction")
public class TransactionProcessController {
@Autowired
private TransactionProcessServiceImplementation transactionService;
@PostMapping("/deposit")
public ResponseEntity<TransactionProcess> deposit(@RequestBody DepositRequest request){
    return ResponseEntity.ok(transactionService.depositAmount(request));
}

    @PostMapping("/withdraw")
    public ResponseEntity<TransactionProcess> withdrawAmount(@RequestBody WithdrawRequest request){
        return ResponseEntity.ok(transactionService.withDrawAmount(request));
    }

    @PostMapping("/transfer")
    public ResponseEntity<TransactionProcess> deposit(@RequestBody TransferRequest request){
        return ResponseEntity.ok(transactionService.transferAmount(request));
    }

}
