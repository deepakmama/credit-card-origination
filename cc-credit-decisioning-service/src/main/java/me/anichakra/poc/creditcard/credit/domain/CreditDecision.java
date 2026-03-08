package me.anichakra.poc.creditcard.credit.domain;

import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "credit_decision")
@Data
public class CreditDecision {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private UUID applicationId;

    private Integer creditScore;

    private BigDecimal dti;

    private String decisionType;    // APPROVED / DENIED / MANUAL_REVIEW

    private String decisionReason;

    private BigDecimal approvedCreditLimit;

    private BigDecimal apr;

    private LocalDateTime decidedAt;

    @PrePersist
    public void prePersist() {
        decidedAt = LocalDateTime.now();
    }
}
