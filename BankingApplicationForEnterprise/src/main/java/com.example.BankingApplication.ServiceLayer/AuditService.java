package com.example.BankingApplication.ServiceLayer;

import com.example.BankingApplication.Entity.AuditLog;
import com.example.BankingApplication.Repositories.AuditRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuditService {
    @Autowired
    private AuditRepository auditRepository;

    public void log(String action,String performedBy,String entityType,Long entityId,String oldValue,String newValue,String status){
        AuditLog auditlogEntity=new AuditLog();
        auditlogEntity.setAction(action);
        auditlogEntity.setPerformedBy(performedBy);
        auditlogEntity.setEntityType(entityType);
        auditlogEntity.setEntityId(entityId);
        auditlogEntity.setOldValue(oldValue);
        auditlogEntity.setNewValue(newValue);
        auditlogEntity.setTimestamp(LocalDateTime.now());
        auditlogEntity.setStatus(status);
        auditRepository.save(auditlogEntity);
    }

}
