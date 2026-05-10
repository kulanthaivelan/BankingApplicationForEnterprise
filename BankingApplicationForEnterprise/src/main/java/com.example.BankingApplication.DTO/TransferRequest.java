package com.example.BankingApplication.DTO;

import java.time.LocalDateTime;

public class TransferRequest {

    private Long sourceAccountId;
    private Long destinationAccountId;
    private Double amount;
    private boolean deferred;
    private LocalDateTime executionDate;
    public Long getSourceAccountId() {
        return sourceAccountId;
    }


    public boolean isDeferred() {
        return deferred;
    }

    public void setDeferred(boolean deferred) {
        this.deferred = deferred;
    }

    public LocalDateTime getExecutionDate() {
        return executionDate;
    }

    public void setExecutionDate(LocalDateTime executionDate) {
        this.executionDate = executionDate;
    }

    public void setSourceAccountId(Long sourceAccountId) {
        this.sourceAccountId = sourceAccountId;
    }

    public Long getDestinationAccountId() {
        return destinationAccountId;
    }

    public void setDestinationAccountId(Long destinationAccountId) {
        this.destinationAccountId = destinationAccountId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}
