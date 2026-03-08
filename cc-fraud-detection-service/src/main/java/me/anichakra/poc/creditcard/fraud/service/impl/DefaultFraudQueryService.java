package me.anichakra.poc.creditcard.fraud.service.impl;

import me.anichakra.poc.creditcard.fraud.domain.FraudResult;
import me.anichakra.poc.creditcard.fraud.repo.FraudResultRepository;
import me.anichakra.poc.creditcard.fraud.service.FraudQueryService;
import me.anichakra.poc.pilot.framework.annotation.QueryService;

import javax.inject.Inject;
import java.util.UUID;

@QueryService
public class DefaultFraudQueryService implements FraudQueryService {

    @Inject
    private FraudResultRepository fraudResultRepository;

    @Override
    public FraudResult getById(UUID id) {
        return fraudResultRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("FraudResult not found: " + id));
    }

    @Override
    public FraudResult getByApplicationId(UUID applicationId) {
        return fraudResultRepository.findByApplicationId(applicationId)
                .orElseThrow(() -> new RuntimeException("FraudResult not found for application: " + applicationId));
    }
}
