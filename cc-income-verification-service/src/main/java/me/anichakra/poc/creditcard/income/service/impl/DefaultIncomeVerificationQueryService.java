package me.anichakra.poc.creditcard.income.service.impl;

import me.anichakra.poc.creditcard.income.domain.IncomeVerificationResult;
import me.anichakra.poc.creditcard.income.repo.IncomeVerificationResultRepository;
import me.anichakra.poc.creditcard.income.service.IncomeVerificationQueryService;
import me.anichakra.poc.pilot.framework.annotation.QueryService;

import javax.inject.Inject;
import java.util.UUID;

@QueryService
public class DefaultIncomeVerificationQueryService implements IncomeVerificationQueryService {

    @Inject
    private IncomeVerificationResultRepository incomeVerificationResultRepository;

    @Override
    public IncomeVerificationResult getById(UUID id) {
        return incomeVerificationResultRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("IncomeVerificationResult not found: " + id));
    }

    @Override
    public IncomeVerificationResult getByApplicationId(UUID applicationId) {
        return incomeVerificationResultRepository.findByApplicationId(applicationId)
                .orElseThrow(() -> new RuntimeException("IncomeVerificationResult not found for application: " + applicationId));
    }
}
