package com.example.BankingApplication.Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class TransactionProcess {
@Id
@GeneratedValue(strategy= GenerationType.IDENTITY)
private Long id;

private double amount;
@Enumerated(EnumType.STRING)
private TransactionType transactiontype;

private LocalDateTime timeStamp;
    @Enumerated(EnumType.STRING)
private TransactionStatusEnum status;
   @ManyToOne
   @JoinColumn(name="source_account_id")
private Account sourceAccount;
@ManyToOne
@JoinColumn(name="destination_account_id")
private Account destinationAccount;

    public TransactionProcess() {
    }

    public TransactionProcess(Long id, double amount, TransactionType transactiontype, LocalDateTime timeStamp, TransactionStatusEnum status, Account sourceAccount, Account destinationAccount) {
        this.id = id;
        this.amount = amount;
        this.transactiontype = transactiontype;
        this.timeStamp = timeStamp;
        this.status = status;
        this.sourceAccount = sourceAccount;
        this.destinationAccount = destinationAccount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public TransactionType getTransactiontype() {
        return transactiontype;
    }

    public void setTransactiontype(TransactionType transactiontype) {
        this.transactiontype = transactiontype;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

    public TransactionStatusEnum getStatus() {
        return status;
    }

    public void setStatus(TransactionStatusEnum status) {
        this.status = status;
    }

    public Account getSourceAccount() {
        return sourceAccount;
    }

    public void setSourceAccount(Account sourceAccount) {
        this.sourceAccount = sourceAccount;
    }

    public Account getDestinationAccount() {
        return destinationAccount;
    }

    public void setDestinationAccount(Account destinationAccount) {
        this.destinationAccount = destinationAccount;
    }
}




