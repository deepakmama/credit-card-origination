package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Local DTO matching cc-income-verification-service IncomeVerificationResult response.
 */
@Data
public class IncomeVerificationResult {
    private UUID id;
    private UUID applicationId;
    private BigDecimal monthlyIncome;
    private Boolean incomeVerified;
    private Integer cashflowScore;
    private Integer stabilityScore;
    private String recommendation;
    private LocalDateTime verifiedAt;
}
