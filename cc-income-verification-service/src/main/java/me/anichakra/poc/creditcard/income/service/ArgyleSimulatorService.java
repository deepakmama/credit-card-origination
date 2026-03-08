package me.anichakra.poc.creditcard.income.service;

import java.math.BigDecimal;

public interface ArgyleSimulatorService {
    BigDecimal getMonthlyIncome(String ssn, BigDecimal statedAnnualIncome);
    boolean isIncomeVerified(String ssn, BigDecimal statedAnnualIncome);
    int getCashflowScore(String ssn);
    int getStabilityScore(String ssn);
    String getRecommendation(int cashflowScore, int stabilityScore, boolean incomeVerified);
}
