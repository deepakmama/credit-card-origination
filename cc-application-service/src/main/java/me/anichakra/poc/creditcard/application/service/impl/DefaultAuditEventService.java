package me.anichakra.poc.creditcard.application.service.impl;

import me.anichakra.poc.creditcard.application.domain.AuditEvent;
import me.anichakra.poc.creditcard.application.repo.AuditEventRepository;
import me.anichakra.poc.creditcard.application.service.AuditEventService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@CommandService
public class DefaultAuditEventService implements AuditEventService {

    @Inject
    private AuditEventRepository auditEventRepository;

    @Override
    public void log(UUID applicationId, String eventType, String oldStatus, String newStatus,
                    String actor, String reason, String metadata) {
        AuditEvent event = new AuditEvent();
        event.setApplicationId(applicationId);
        event.setEventType(eventType);
        event.setOldStatus(oldStatus);
        event.setNewStatus(newStatus);
        event.setActor(actor != null ? actor : "SYSTEM");
        event.setReason(reason);
        event.setMetadata(metadata);
        auditEventRepository.save(event);
    }

    @Override
    public List<AuditEvent> getByApplicationId(UUID applicationId) {
        return auditEventRepository.findByApplicationIdOrderByTimestampAsc(applicationId);
    }
}
