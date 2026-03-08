package me.anichakra.poc.creditcard.income.service.impl;

import me.anichakra.poc.creditcard.income.service.ArgyleSimulatorService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class DefaultArgyleSimulatorService implements ArgyleSimulatorService {

    @Override
    public BigDecimal getMonthlyIncome(String ssn, BigDecimal statedAnnualIncome) {
        // Verified income slightly differs from stated (within 10%)
        double factor = 0.90 + (Math.abs(ssn.hashCode()) % 11) / 100.0;
        return statedAnnualIncome.multiply(BigDecimal.valueOf(factor))
                .divide(BigDecimal.valueOf(12), 2, RoundingMode.HALF_UP);
    }

    @Override
    public boolean isIncomeVerified(String ssn, BigDecimal statedAnnualIncome) {
        // SSN 000-00-0000 fails income verification
        return !"000-00-0000".equals(ssn);
    }

    @Override
    public int getCashflowScore(String ssn) {
        if ("000-00-0000".equals(ssn)) return 612;
        if ("123-45-6789".equals(ssn)) return 850;
        if ("111-11-1111".equals(ssn)) return 625;
        if ("333-33-3333".equals(ssn)) return 780;
        int hash = Math.abs(ssn.hashCode());
        return 650 + (hash % 349);  // 650–999
    }

    @Override
    public int getStabilityScore(String ssn) {
        int hash = Math.abs(ssn.hashCode());
        return 55 + (hash % 44);  // 55–99
    }

    @Override
    public String getRecommendation(int cashflowScore, int stabilityScore, boolean incomeVerified) {
        if (!incomeVerified || cashflowScore < 640) {
            return "DECLINE";
        } else if (cashflowScore < 700 || stabilityScore < 65) {
            return "MANUAL_REVIEW";
        } else {
            return "APPROVE";
        }
    }
}
