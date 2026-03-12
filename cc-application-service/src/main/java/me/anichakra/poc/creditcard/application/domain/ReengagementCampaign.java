package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "reengagement_campaign")
@Data
public class ReengagementCampaign {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private UUID applicationId;

    private String applicantEmail;

    private String applicantName;

    private String denialReason;

    private LocalDateTime scheduledAt;

    private Integer dayOffset;   // 30, 60, or 90

    private String status;       // SCHEDULED / SENT / CANCELLED

    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        if (status == null) {
            status = "SCHEDULED";
        }
    }
}
