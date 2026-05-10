package com.example.BankingApplication.Entity;


import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@JsonInclude(JsonInclude.Include.NON_NULL)
@Table(name="accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String accountNumber;
    private double balance;
    private String accountType;
    private String status;
    private Double dailyLimit;
    private Double monthlyLimit;
    private boolean overDraftEnabled;
    private Double overDraftLimit;

    private Double minimumBalance;
    private LocalDate belowMinSince;
    private boolean penaltyExempt;
    private boolean flagged;
    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    public boolean isOverDraftEnabled() {
        return overDraftEnabled;
    }

    public void setOverDraftEnabled(boolean overDraftEnabled) {
        this.overDraftEnabled = overDraftEnabled;
    }

    public Double getOverDraftLimit() {
        return overDraftLimit;
    }

    public void setOverDraftLimit(Double overDraftLimit) {
        this.overDraftLimit = overDraftLimit;
    }

    public Double getDailyLimit() {
        return dailyLimit;
    }

    public void setDailyLimit(Double dailyLimit) {
        this.dailyLimit = dailyLimit;
    }

    public Double getMonthlyLimit() {
        return monthlyLimit;
    }

    public void setMonthlyLimit(Double monthlyLimit) {
        this.monthlyLimit = monthlyLimit;
    }

    public Account() {
    }

    public Account(Long id, String accountNumber, double balance, String accountType, String status, Double dailyLimit, Double monthlyLimit, boolean overDraftEnabled, Double overDraftLimit, Double minimumBalance, LocalDate belowMinSince, boolean penaltyExempt, boolean flagged, User user) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.accountType = accountType;
        this.status = status;
        this.dailyLimit = dailyLimit;
        this.monthlyLimit = monthlyLimit;
        this.overDraftEnabled = overDraftEnabled;
        this.overDraftLimit = overDraftLimit;
        this.minimumBalance = minimumBalance;
        this.belowMinSince = belowMinSince;
        this.penaltyExempt = penaltyExempt;
        this.flagged = flagged;
        this.user = user;
    }

    public Double getMinimumBalance() {
        return minimumBalance;
    }

    public void setMinimumBalance(Double minimumBalance) {
        this.minimumBalance = minimumBalance;
    }

    public LocalDate getBelowMinSince() {
        return belowMinSince;
    }

    public void setBelowMinSince(LocalDate belowMinSince) {
        this.belowMinSince = belowMinSince;
    }

    public boolean isPenaltyExempt() {
        return penaltyExempt;
    }

    public void setPenaltyExempt(boolean penaltyExempt) {
        this.penaltyExempt = penaltyExempt;
    }

    public boolean isFlagged() {
        return flagged;
    }

    public void setFlagged(boolean flagged) {
        this.flagged = flagged;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
