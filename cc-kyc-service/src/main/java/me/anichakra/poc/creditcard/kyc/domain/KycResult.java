package me.anichakra.poc.creditcard.kyc.domain;

import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "kyc_result")
@Data
public class KycResult {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private UUID applicationId;

    private Boolean identityVerified;

    private Boolean watchlistMatch;

    private String riskLevel;   // LOW / MEDIUM / HIGH

    private String riskReason;

    private LocalDateTime verifiedAt;

    @PrePersist
    public void prePersist() {
        verifiedAt = LocalDateTime.now();
    }
}
