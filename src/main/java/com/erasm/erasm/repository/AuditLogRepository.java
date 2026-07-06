package com.erasm.erasm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erasm.erasm.entity.AuditLog;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

}