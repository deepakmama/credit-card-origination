package me.anichakra.poc.creditcard.fraud.domain;

import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "fraud_result")
@Data
public class FraudResult {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private UUID applicationId;

    private Integer fraudScore;     // 0–100

    private String signals;         // comma-separated: VELOCITY, ADDRESS_MISMATCH, etc.

    private String recommendation;  // APPROVE / REVIEW / DECLINE

    private LocalDateTime evaluatedAt;

    @PrePersist
    public void prePersist() {
        evaluatedAt = LocalDateTime.now();
    }
}
