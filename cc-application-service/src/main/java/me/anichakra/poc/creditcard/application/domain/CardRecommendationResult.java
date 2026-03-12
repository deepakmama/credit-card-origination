package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class CardRecommendationResult {
    private String recommendedCard;
    private String cardName;
    private String confidence; // HIGH or MEDIUM
    private List<String> primaryReasons;
    private String alternativeCard;
    private String alternativeCardName;
    private BigDecimal estimatedDti;
    private String rationale;
}
