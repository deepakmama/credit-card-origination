package me.anichakra.poc.creditcard.application.service.impl;

import me.anichakra.poc.creditcard.application.domain.PrequalificationRequest;
import me.anichakra.poc.creditcard.application.domain.PrequalificationResult;
import me.anichakra.poc.creditcard.application.service.PrequalificationService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;

import java.math.BigDecimal;
import java.math.RoundingMode;

@CommandService
public class DefaultPrequalificationService implements PrequalificationService {

    @Override
    public PrequalificationResult evaluate(PrequalificationRequest request) {
        PrequalificationResult result = new PrequalificationResult();

        BigDecimal income = request.getAnnualIncome();
        BigDecimal housing = request.getMonthlyHousingPayment();

        // Calculate DTI: (monthlyHousingPayment / (annualIncome/12)) * 100
        BigDecimal monthlyIncome = income.divide(BigDecimal.valueOf(12), 2, RoundingMode.HALF_UP);
        BigDecimal dti = BigDecimal.ZERO;
        if (monthlyIncome.compareTo(BigDecimal.ZERO) > 0 && housing != null) {
            dti = housing.divide(monthlyIncome, 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100))
                    .setScale(1, RoundingMode.HALF_UP);
        }
        result.setEstimatedDti(dti);

        // Suggest card type
        String suggestedCard = suggestCard(request.getCardType(), income);
        result.setSuggestedCard(suggestedCard);
        result.setSuggestedCardName(cardDisplayName(suggestedCard));

        // Determine outcome
        boolean likelyIncome = income.compareTo(BigDecimal.valueOf(60000)) >= 0;
        boolean likelyDti = dti.compareTo(BigDecimal.valueOf(36)) <= 0;
        boolean conditionalIncome = income.compareTo(BigDecimal.valueOf(35000)) >= 0;
        boolean conditionalDti = dti.compareTo(BigDecimal.valueOf(50)) <= 0;

        if (likelyIncome && likelyDti) {
            result.setOutcome("LIKELY");
            result.setMessage("Great news! Based on your income and debt-to-income ratio, you're likely to qualify.");
            result.setRationale(String.format("Annual income $%.0f and DTI %.1f%% are well within our guidelines.",
                    income, dti));
        } else if (conditionalIncome && conditionalDti) {
            result.setOutcome("CONDITIONAL");
            result.setMessage("You may qualify. A full review of your credit history will determine the final decision.");
            result.setRationale(String.format("Your DTI of %.1f%% or income may need further review.", dti));
        } else {
            result.setOutcome("UNLIKELY");
            result.setMessage("Based on the information provided, approval is unlikely at this time.");
            result.setRationale(String.format(
                    "Annual income $%.0f and DTI %.1f%% do not currently meet our minimum requirements.", income, dti));
        }

        return result;
    }

    private String suggestCard(String requestedCardType, BigDecimal income) {
        if ("BALANCE_TRANSFER".equals(requestedCardType)) {
            return "BALANCE_TRANSFER";
        }
        if (income.compareTo(BigDecimal.valueOf(70000)) >= 0) {
            return "CASH_BACK";
        }
        return "NEW_TO_CREDIT";
    }

    private String cardDisplayName(String cardType) {
        switch (cardType) {
            case "CASH_BACK": return "Summit Reserve";
            case "BALANCE_TRANSFER": return "Summit";
            case "NEW_TO_CREDIT": return "Amp";
            default: return cardType;
        }
    }
}
