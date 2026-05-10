package com.example.BankingApplication.DTO;

public class CreateAccountRequest {
    private Long userId;
    private String AccountType;
    private double initialBalance;
    private Double dailyLimit;
    private Double monthlyLimit;
    private Boolean overdraftEnabled;
    private Double overdraftLimit;

    private boolean metroCity;

    public CreateAccountRequest(Long userId, String accountType, double initialBalance, Double dailyLimit, Double monthlyLimit, Boolean overdraftEnabled, Double overdraftLimit) {
        this.userId = userId;
        AccountType = accountType;
        this.initialBalance = initialBalance;
        this.dailyLimit = dailyLimit;
        this.monthlyLimit = monthlyLimit;
        this.overdraftEnabled = overdraftEnabled;
        this.overdraftLimit = overdraftLimit;
    }

    public boolean isMetroCity() {
        return metroCity;
    }

    public void setMetroCity(boolean metroCity) {
        this.metroCity = metroCity;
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

    public Boolean getOverdraftEnabled() {
        return overdraftEnabled;
    }

    public void setOverdraftEnabled(Boolean overdraftEnabled) {
        this.overdraftEnabled = overdraftEnabled;
    }

    public Double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(Double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    public CreateAccountRequest() {

    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getAccountType() {
        return AccountType;
    }

    public void setAccountType(String accountType) {
        AccountType = accountType;
    }

    public double getInitialBalance() {
        return initialBalance;
    }

    public void setInitialBalance(double initialBalance) {
        this.initialBalance = initialBalance;
    }
}
