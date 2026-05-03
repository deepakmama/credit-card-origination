package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "config_change_request")
@Data
public class ConfigChangeRequest {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private String configKey;

    @Column(nullable = false)
    private String category;

    private String dataType;

    private String description;

    @Column(nullable = false)
    private String previousValue;

    @Column(nullable = false)
    private String proposedValue;

    @Column(nullable = false)
    private String requestedBy;

    private LocalDateTime requestedAt;

    // PENDING_APPROVAL | APPROVED | REJECTED | PUBLISHED
    @Column(nullable = false)
    private String status;

    private String reviewedBy;
    private LocalDateTime reviewedAt;

    @Column(length = 1000)
    private String reviewComments;

    private String publishedBy;
    private LocalDateTime publishedAt;

    @PrePersist
    public void prePersist() {
        requestedAt = LocalDateTime.now();
    }
}
