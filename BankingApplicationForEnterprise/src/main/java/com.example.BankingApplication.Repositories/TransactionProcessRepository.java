package com.example.BankingApplication.Repositories;

import com.example.BankingApplication.Entity.TransactionProcess;
import com.example.BankingApplication.Entity.TransactionStatusEnum;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionProcessRepository extends JpaRepository<TransactionProcess,Long> {
    @Query("SELECT COALESCE(SUM(t.amount),0) FROM TransactionProcess t " +
            "WHERE t.sourceAccount.id = :accountId " +
            "AND t.timeStamp BETWEEN :start AND :end")
    Double getTotalTransactionAmount(
            @Param("accountId") Long accountId,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );
    List<TransactionProcess> findByStatus(TransactionStatusEnum statusEnum);
    @Query("""
        SELECT t FROM TransactionProcess t
        WHERE
        (
            t.sourceAccount.id = :accountId
            OR
            t.destinationAccount.id = :accountId
        )
        AND
        t.timeStamp BETWEEN :startDate AND :endDate
        ORDER BY t.timeStamp DESC
    """)
    List<TransactionProcess> findStatementTransactions(
            @Param("accountId") Long accountId,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );

}
