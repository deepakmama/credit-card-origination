package me.anichakra.poc.creditcard.credit.domain;

import lombok.Data;

import java.math.BigDecimal;

/**
 * Drools working memory fact for credit decisioning rules.
 */
@Data
public class CreditDecisionFact {

    private int creditScore;
    private BigDecimal dti;
    private String cardType;           // CASH_BACK / BALANCE_TRANSFER / NEW_TO_CREDIT
    private BigDecimal requestedCreditLimit;
    private BigDecimal annualIncome;

    // Outputs set by rules
    private String decisionType;       // APPROVED / DENIED / MANUAL_REVIEW
    private String decisionReason;
    private BigDecimal approvedCreditLimit;
    private BigDecimal apr;
}
