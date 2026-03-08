package me.anichakra.poc.creditcard.kyc.service.impl;

import me.anichakra.poc.creditcard.kyc.domain.KycResult;
import me.anichakra.poc.creditcard.kyc.repo.KycResultRepository;
import me.anichakra.poc.creditcard.kyc.service.KycQueryService;
import me.anichakra.poc.pilot.framework.annotation.QueryService;

import javax.inject.Inject;
import java.util.UUID;

@QueryService
public class DefaultKycQueryService implements KycQueryService {

    @Inject
    private KycResultRepository kycResultRepository;

    @Override
    public KycResult getById(UUID id) {
        return kycResultRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("KycResult not found: " + id));
    }

    @Override
    public KycResult getByApplicationId(UUID applicationId) {
        return kycResultRepository.findByApplicationId(applicationId)
                .orElseThrow(() -> new RuntimeException("KycResult not found for application: " + applicationId));
    }
}
