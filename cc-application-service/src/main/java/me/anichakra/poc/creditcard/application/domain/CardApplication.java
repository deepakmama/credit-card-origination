package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "card_application")
@Data
@DynamicUpdate
public class CardApplication {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Valid
    @Embedded
    private Applicant applicant;

    @Valid
    @NotNull
    @Embedded
    private CardRequest cardRequest;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    private LocalDateTime submittedAt;
    private LocalDateTime updatedAt;

    // KYC results
    private String kycResultId;
    private Boolean kycVerified;
    private String kycRiskLevel;
    private String kycRiskReason;

    // Fraud results
    private String fraudResultId;
    private Integer fraudScore;
    private String fraudRecommendation;

    // Credit decision
    private String creditDecisionId;
    private Integer creditScore;
    private BigDecimal dti;
    private BigDecimal approvedCreditLimit;
    private BigDecimal apr;
    private String decisionType;
    private String decisionReason;

    // Income verification
    private String incomeVerificationId;
    private Integer cashflowScore;
    private BigDecimal monthlyIncome;
    private Boolean incomeVerified;

    // Issued card
    private String issuedCardId;
    private String maskedCardNumber;
    private String virtualCardNumber;
    private BigDecimal creditLimit;
    private BigDecimal finalApr;
    private String cardNetwork;
    private String activationStatus;
    private LocalDateTime activatedAt;

    // Auth User (from cc-auth-user-service)
    private String authUserId;
    private String authUserFirstName;
    private String authUserLastName;
    private String authUserRelationship;

    // Balance Transfer (from cc-balance-transfer-service)
    private String balanceTransferId;
    private String balanceTransferReferenceNumber;
    private String balanceTransferStatus;
    private Integer balanceTransferEstimatedDays;

    // A/B Testing
    private UUID abTestExperimentId;
    private UUID abTestVariantId;

    // Paperless enrollment
    private Boolean paperlessEnrolled;
    private LocalDateTime paperlessEnrolledAt;

    @PrePersist
    public void prePersist() {
        submittedAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (status == null) {
            status = ApplicationStatus.SUBMITTED;
        }
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
