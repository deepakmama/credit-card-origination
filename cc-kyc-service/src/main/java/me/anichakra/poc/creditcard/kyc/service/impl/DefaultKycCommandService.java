package me.anichakra.poc.creditcard.kyc.service.impl;

import me.anichakra.poc.creditcard.kyc.domain.CardApplicationInput;
import me.anichakra.poc.creditcard.kyc.domain.KycResult;
import me.anichakra.poc.creditcard.kyc.repo.KycResultRepository;
import me.anichakra.poc.creditcard.kyc.service.KycCommandService;
import me.anichakra.poc.creditcard.kyc.service.KycSimulatorService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;

import javax.inject.Inject;

@CommandService
public class DefaultKycCommandService implements KycCommandService {

    @Inject
    private KycSimulatorService kycSimulatorService;

    @Inject
    private KycResultRepository kycResultRepository;

    @Override
    public KycResult verify(CardApplicationInput input) {
        String ssn = input.getSsn();

        KycResult result = new KycResult();
        result.setApplicationId(input.getApplicationId());
        result.setIdentityVerified(kycSimulatorService.isIdentityVerified(ssn));
        result.setWatchlistMatch(kycSimulatorService.isWatchlistMatch(ssn));
        result.setRiskLevel(kycSimulatorService.getRiskLevel(ssn));
        result.setRiskReason(kycSimulatorService.getRiskReason(ssn));

        return kycResultRepository.saveAndFlush(result);
    }
}
