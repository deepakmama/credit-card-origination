package me.anichakra.poc.creditcard.application.repo;

import me.anichakra.poc.creditcard.application.domain.AuditEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AuditEventRepository extends JpaRepository<AuditEvent, UUID> {
    List<AuditEvent> findByApplicationIdOrderByTimestampAsc(UUID applicationId);
}
