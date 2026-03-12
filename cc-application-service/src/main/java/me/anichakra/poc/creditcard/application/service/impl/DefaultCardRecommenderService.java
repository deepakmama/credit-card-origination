package me.anichakra.poc.creditcard.application.service.impl;

import me.anichakra.poc.creditcard.application.domain.CardRecommendationRequest;
import me.anichakra.poc.creditcard.application.domain.CardRecommendationResult;
import me.anichakra.poc.creditcard.application.service.CardRecommenderService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@CommandService
public class DefaultCardRecommenderService implements CardRecommenderService {

    @Override
    public CardRecommendationResult recommend(CardRecommendationRequest request) {
        CardRecommendationResult result = new CardRecommendationResult();

        BigDecimal annualIncome = request.getAnnualIncome() != null ? request.getAnnualIncome() : BigDecimal.ZERO;
        BigDecimal monthlyHousing = request.getMonthlyHousingPayment() != null ? request.getMonthlyHousingPayment() : BigDecimal.ZERO;
        String employmentType = request.getEmploymentType() != null ? request.getEmploymentType() : "";
        Boolean existingBank = request.getExistingBankRelationship();
        Boolean needsBalance = request.getNeedsBalanceTransfer();

        // Calculate DTI
        BigDecimal monthlyIncome = annualIncome.divide(BigDecimal.valueOf(12), 2, RoundingMode.HALF_UP);
        BigDecimal dti = BigDecimal.ZERO;
        if (monthlyIncome.compareTo(BigDecimal.ZERO) > 0) {
            dti = monthlyHousing.divide(monthlyIncome, 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100))
                    .setScale(2, RoundingMode.HALF_UP);
        }
        result.setEstimatedDti(dti);

        List<String> reasons = new ArrayList<>();
        String recommendedCard;
        String confidence;
        String cardName;

        // Rule 1: Balance transfer need
        if (Boolean.TRUE.equals(needsBalance)) {
            recommendedCard = "BALANCE_TRANSFER";
            cardName = "Balance Transfer Card";
            confidence = "HIGH";
            reasons.add("You indicated a need to transfer balances from other cards");
            reasons.add("Balance Transfer Card offers 0% intro APR for balance transfers");
            reasons.add("Helps consolidate debt at lower interest rates");
            result.setAlternativeCard("CASH_BACK");
            result.setAlternativeCardName("Cash Back Card");
            result.setRationale("Balance transfer card is the best fit given your explicit need to consolidate debt.");
        }
        // Rule 2: Low income or student/unemployed
        else if (annualIncome.compareTo(BigDecimal.valueOf(30000)) < 0 ||
                "STUDENT".equalsIgnoreCase(employmentType) || "UNEMPLOYED".equalsIgnoreCase(employmentType)) {
            recommendedCard = "NEW_TO_CREDIT";
            cardName = "New to Credit Card";
            confidence = "HIGH";
            if (annualIncome.compareTo(BigDecimal.valueOf(30000)) < 0) {
                reasons.add("Your income level qualifies for our credit-building card");
            }
            if ("STUDENT".equalsIgnoreCase(employmentType)) {
                reasons.add("Designed for students building credit history");
            }
            if ("UNEMPLOYED".equalsIgnoreCase(employmentType)) {
                reasons.add("Lower credit requirements to help establish credit");
            }
            reasons.add("No annual fee to minimize financial burden");
            reasons.add("Includes credit education resources");
            result.setAlternativeCard("BALANCE_TRANSFER");
            result.setAlternativeCardName("Balance Transfer Card");
            result.setRationale("New to Credit card provides the best starting point for building credit history.");
        }
        // Rule 3: Existing bank relationship, high income, low DTI
        else if (Boolean.TRUE.equals(existingBank) &&
                annualIncome.compareTo(BigDecimal.valueOf(70000)) >= 0 &&
                dti.compareTo(BigDecimal.valueOf(36)) <= 0) {
            recommendedCard = "CASH_BACK";
            cardName = "Cash Back Card";
            confidence = "HIGH";
            reasons.add("As an existing bank customer, you qualify for our premium Cash Back Card");
            reasons.add("Your income of $" + annualIncome.setScale(0, RoundingMode.HALF_UP) + " meets premium tier requirements");
            reasons.add("Your DTI of " + dti + "% is well within acceptable range");
            reasons.add("Earn up to 3% cash back on everyday purchases");
            result.setAlternativeCard("REWARDS");
            result.setAlternativeCardName("Rewards Card");
            result.setRationale("Premium Cash Back Card rewards your loyalty and strong financial profile.");
        }
        // Rule 4: Good income and acceptable DTI
        else if (annualIncome.compareTo(BigDecimal.valueOf(50000)) >= 0 &&
                dti.compareTo(BigDecimal.valueOf(43)) <= 0) {
            recommendedCard = "CASH_BACK";
            cardName = "Cash Back Card";
            confidence = "MEDIUM";
            reasons.add("Your income level qualifies for our Cash Back Card");
            reasons.add("Your DTI of " + dti + "% is within acceptable range");
            reasons.add("Earn cash back on everyday purchases");
            result.setAlternativeCard("REWARDS");
            result.setAlternativeCardName("Rewards Card");
            result.setRationale("Cash Back Card offers good value based on your income and financial profile.");
        }
        // Default
        else {
            recommendedCard = "NEW_TO_CREDIT";
            cardName = "New to Credit Card";
            confidence = "MEDIUM";
            reasons.add("This card helps establish or rebuild credit history");
            reasons.add("Lower approval requirements with manageable limits");
            reasons.add("Pathway to upgrade to premium cards over time");
            result.setAlternativeCard("BALANCE_TRANSFER");
            result.setAlternativeCardName("Balance Transfer Card");
            result.setRationale("Starting with New to Credit card provides the best path to building a strong credit profile.");
        }

        result.setRecommendedCard(recommendedCard);
        result.setCardName(cardName);
        result.setConfidence(confidence);
        result.setPrimaryReasons(reasons);

        return result;
    }
}
