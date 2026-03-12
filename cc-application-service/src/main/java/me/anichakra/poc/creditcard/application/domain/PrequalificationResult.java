package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PrequalificationResult {
    private String outcome;          // LIKELY / CONDITIONAL / UNLIKELY
    private String message;
    private String suggestedCard;    // card type enum name
    private String suggestedCardName;
    private BigDecimal estimatedDti;
    private String rationale;
}
