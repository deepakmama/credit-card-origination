package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CardRecommendationRequest {
    private BigDecimal annualIncome;
    private BigDecimal monthlyHousingPayment;
    private String employmentType;
    private Boolean existingBankRelationship;
    private Boolean needsBalanceTransfer;
}
