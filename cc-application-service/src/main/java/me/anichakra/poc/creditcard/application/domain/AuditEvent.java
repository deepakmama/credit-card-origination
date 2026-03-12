package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "audit_event")
@Data
public class AuditEvent {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private UUID applicationId;

    private String eventType;   // PIPELINE / MANUAL_OVERRIDE / ACTIVATION

    private String oldStatus;

    private String newStatus;

    private String actor;       // SYSTEM / UNDERWRITER

    private String reason;

    @Column(columnDefinition = "TEXT")
    private String metadata;

    private LocalDateTime timestamp;

    @PrePersist
    public void prePersist() {
        timestamp = LocalDateTime.now();
    }
}
