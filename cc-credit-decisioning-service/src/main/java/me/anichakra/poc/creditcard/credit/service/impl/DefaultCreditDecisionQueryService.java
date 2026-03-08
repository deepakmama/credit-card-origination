package me.anichakra.poc.creditcard.credit.service.impl;

import me.anichakra.poc.creditcard.credit.domain.CreditDecision;
import me.anichakra.poc.creditcard.credit.repo.CreditDecisionRepository;
import me.anichakra.poc.creditcard.credit.service.CreditDecisionQueryService;
import me.anichakra.poc.pilot.framework.annotation.QueryService;

import javax.inject.Inject;
import java.util.UUID;

@QueryService
public class DefaultCreditDecisionQueryService implements CreditDecisionQueryService {

    @Inject
    private CreditDecisionRepository creditDecisionRepository;

    @Override
    public CreditDecision getById(UUID id) {
        return creditDecisionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("CreditDecision not found: " + id));
    }

    @Override
    public CreditDecision getByApplicationId(UUID applicationId) {
        return creditDecisionRepository.findByApplicationId(applicationId)
                .orElseThrow(() -> new RuntimeException("CreditDecision not found for application: " + applicationId));
    }
}
