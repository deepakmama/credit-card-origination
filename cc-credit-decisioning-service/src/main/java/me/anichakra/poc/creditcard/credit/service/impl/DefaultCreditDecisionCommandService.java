package me.anichakra.poc.creditcard.credit.service.impl;

import me.anichakra.poc.creditcard.credit.domain.CardApplicationInput;
import me.anichakra.poc.creditcard.credit.domain.CreditDecision;
import me.anichakra.poc.creditcard.credit.domain.CreditDecisionFact;
import me.anichakra.poc.creditcard.credit.repo.CreditDecisionRepository;
import me.anichakra.poc.creditcard.credit.service.CreditBureauSimulatorService;
import me.anichakra.poc.creditcard.credit.service.CreditDecisionCommandService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

import javax.inject.Inject;
import java.math.BigDecimal;
import java.math.RoundingMode;

@CommandService
public class DefaultCreditDecisionCommandService implements CreditDecisionCommandService {

    @Inject
    private CreditBureauSimulatorService creditBureauSimulatorService;

    @Inject
    private KieContainer kieContainer;

    @Inject
    private CreditDecisionRepository creditDecisionRepository;

    @Override
    public CreditDecision decide(CardApplicationInput input) {
        int creditScore = creditBureauSimulatorService.getCreditScore(input.getSsn());

        // Calculate DTI: (monthly housing + estimated monthly payment) / monthly income * 100
        BigDecimal monthlyIncome = input.getAnnualIncome()
                .divide(BigDecimal.valueOf(12), 2, RoundingMode.HALF_UP);
        BigDecimal monthlyHousing = input.getMonthlyHousingPayment() != null
                ? input.getMonthlyHousingPayment() : BigDecimal.ZERO;
        BigDecimal dti = monthlyHousing
                .divide(monthlyIncome, 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100)).setScale(2, RoundingMode.HALF_UP);

        // Build Drools fact
        CreditDecisionFact fact = new CreditDecisionFact();
        fact.setCreditScore(creditScore);
        fact.setDti(dti);
        fact.setCardType(input.getCardType());
        fact.setRequestedCreditLimit(input.getRequestedCreditLimit());
        fact.setAnnualIncome(input.getAnnualIncome());

        // Fire Drools rules
        KieSession kieSession = kieContainer.newKieSession();
        try {
            kieSession.insert(fact);
            kieSession.fireAllRules();
        } finally {
            kieSession.dispose();
        }

        // Default to MANUAL_REVIEW if no rule fired
        if (fact.getDecisionType() == null) {
            fact.setDecisionType("MANUAL_REVIEW");
            fact.setDecisionReason("No applicable rule matched; flagged for manual review");
        }

        CreditDecision decision = new CreditDecision();
        decision.setApplicationId(input.getApplicationId());
        decision.setCreditScore(creditScore);
        decision.setDti(dti);
        decision.setDecisionType(fact.getDecisionType());
        decision.setDecisionReason(fact.getDecisionReason());
        decision.setApprovedCreditLimit(fact.getApprovedCreditLimit());
        decision.setApr(fact.getApr());

        return creditDecisionRepository.saveAndFlush(decision);
    }
}
