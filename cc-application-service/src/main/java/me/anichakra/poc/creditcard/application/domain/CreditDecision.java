package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Local DTO matching cc-credit-decisioning-service CreditDecision response.
 */
@Data
public class CreditDecision {
    private UUID id;
    private UUID applicationId;
    private Integer creditScore;
    private BigDecimal dti;
    private String decisionType;
    private String decisionReason;
    private BigDecimal approvedCreditLimit;
    private BigDecimal apr;
    private LocalDateTime decidedAt;
}
