package me.anichakra.poc.creditcard.income.domain;

import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "income_verification_result")
@Data
public class IncomeVerificationResult {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private UUID applicationId;

    private BigDecimal monthlyIncome;

    private Boolean incomeVerified;

    private Integer cashflowScore;      // 600–999

    private Integer stabilityScore;     // 50–99

    private String recommendation;      // APPROVE / DECLINE / MANUAL_REVIEW

    private LocalDateTime verifiedAt;

    @PrePersist
    public void prePersist() {
        verifiedAt = LocalDateTime.now();
    }
}
