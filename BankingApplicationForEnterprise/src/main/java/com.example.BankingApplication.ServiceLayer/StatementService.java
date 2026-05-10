package com.example.BankingApplication.ServiceLayer;

import java.time.LocalDate;

public interface StatementService {

byte[] generateStatement(Long accountId, LocalDate startDate,LocalDate endDate);
}
