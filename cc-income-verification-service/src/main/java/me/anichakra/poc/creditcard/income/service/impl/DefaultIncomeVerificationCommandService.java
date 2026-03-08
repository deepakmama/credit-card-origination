package me.anichakra.poc.creditcard.income.service.impl;

import me.anichakra.poc.creditcard.income.domain.CardApplicationInput;
import me.anichakra.poc.creditcard.income.domain.IncomeVerificationResult;
import me.anichakra.poc.creditcard.income.repo.IncomeVerificationResultRepository;
import me.anichakra.poc.creditcard.income.service.ArgyleSimulatorService;
import me.anichakra.poc.creditcard.income.service.IncomeVerificationCommandService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;

import javax.inject.Inject;
import java.math.BigDecimal;

@CommandService
public class DefaultIncomeVerificationCommandService implements IncomeVerificationCommandService {

    @Inject
    private ArgyleSimulatorService argyleSimulatorService;

    @Inject
    private IncomeVerificationResultRepository incomeVerificationResultRepository;

    @Override
    public IncomeVerificationResult verify(CardApplicationInput input) {
        String ssn = input.getSsn();
        BigDecimal statedIncome = input.getAnnualIncome() != null
                ? input.getAnnualIncome() : BigDecimal.valueOf(50000);

        BigDecimal monthlyIncome = argyleSimulatorService.getMonthlyIncome(ssn, statedIncome);
        boolean incomeVerified = argyleSimulatorService.isIncomeVerified(ssn, statedIncome);
        int cashflowScore = argyleSimulatorService.getCashflowScore(ssn);
        int stabilityScore = argyleSimulatorService.getStabilityScore(ssn);
        String recommendation = argyleSimulatorService.getRecommendation(cashflowScore, stabilityScore, incomeVerified);

        IncomeVerificationResult result = new IncomeVerificationResult();
        result.setApplicationId(input.getApplicationId());
        result.setMonthlyIncome(monthlyIncome);
        result.setIncomeVerified(incomeVerified);
        result.setCashflowScore(cashflowScore);
        result.setStabilityScore(stabilityScore);
        result.setRecommendation(recommendation);

        return incomeVerificationResultRepository.saveAndFlush(result);
    }
}
