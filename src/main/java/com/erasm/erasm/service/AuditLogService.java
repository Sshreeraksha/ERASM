
package com.erasm.erasm.service;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.erasm.erasm.entity.AuditLog;
import com.erasm.erasm.repository.AuditLogRepository;

@Service
public class AuditLogService {

    private static final Logger logger =
            LoggerFactory.getLogger(AuditLogService.class);

    private final AuditLogRepository auditLogRepository;

    public AuditLogService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public void saveLog(String action, String performedBy, String entityName) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null &&
            authentication.isAuthenticated() &&
            !"anonymousUser".equals(authentication.getName())) {

            performedBy = authentication.getName();
        }

        AuditLog auditLog = new AuditLog();

        auditLog.setAction(action);
        auditLog.setPerformedBy(performedBy);
        auditLog.setEntityName(entityName);
        auditLog.setActionTime(LocalDateTime.now().toString());

        auditLogRepository.save(auditLog);

        logger.info(
                "Audit Log -> Action: {}, Entity: {}, Performed By: {}",
                action,
                entityName,
                performedBy
        );
    }
}

