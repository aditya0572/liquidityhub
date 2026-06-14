package org.cash.liquidityhub.service;


import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.AuditLog;
import org.cash.liquidityhub.repository.AuditLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuditLogService {

    private final AuditLogRepository auditRepo;
    public void log(String action, Long userId, String entityType, Long recordId) {

        AuditLog log = new AuditLog();
        log.setAction(action);
        log.setUserId(userId);
        log.setEntityType(entityType);
        log.setRecordId(recordId);
        log.setTimestamp(LocalDateTime.now());

        auditRepo.save(log);
    }
}

