package me.anichakra.poc.creditcard.application.service;

import me.anichakra.poc.creditcard.application.domain.AuditEvent;

import java.util.List;
import java.util.UUID;

public interface AuditEventService {
    void log(UUID applicationId, String eventType, String oldStatus, String newStatus,
             String actor, String reason, String metadata);
    List<AuditEvent> getByApplicationId(UUID applicationId);
}
