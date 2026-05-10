package com.example.BankingApplication.Repositories;

import com.example.BankingApplication.Entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditRepository extends JpaRepository<AuditLog,Long> {
}
