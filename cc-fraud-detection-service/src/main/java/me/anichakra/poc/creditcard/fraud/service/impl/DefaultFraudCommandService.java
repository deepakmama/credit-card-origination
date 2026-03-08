package me.anichakra.poc.creditcard.fraud.service.impl;

import me.anichakra.poc.creditcard.fraud.domain.CardApplicationInput;
import me.anichakra.poc.creditcard.fraud.domain.FraudResult;
import me.anichakra.poc.creditcard.fraud.repo.FraudResultRepository;
import me.anichakra.poc.creditcard.fraud.service.FraudCommandService;
import me.anichakra.poc.creditcard.fraud.service.FraudSimulatorService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;

import javax.inject.Inject;

@CommandService
public class DefaultFraudCommandService implements FraudCommandService {

    @Inject
    private FraudSimulatorService fraudSimulatorService;

    @Inject
    private FraudResultRepository fraudResultRepository;

    @Override
    public FraudResult evaluate(CardApplicationInput input) {
        int fraudScore = fraudSimulatorService.getFraudScore(
                input.getSsn(), input.getEmail(), input.getAddress());
        String signals = fraudSimulatorService.getSignals(
                input.getSsn(), input.getEmail(), input.getAddress());
        String recommendation = fraudSimulatorService.getRecommendation(fraudScore);

        FraudResult result = new FraudResult();
        result.setApplicationId(input.getApplicationId());
        result.setFraudScore(fraudScore);
        result.setSignals(signals);
        result.setRecommendation(recommendation);

        return fraudResultRepository.saveAndFlush(result);
    }
}
