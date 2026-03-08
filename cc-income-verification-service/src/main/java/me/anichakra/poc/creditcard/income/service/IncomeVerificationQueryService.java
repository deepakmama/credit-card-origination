package me.anichakra.poc.creditcard.income.service;

import me.anichakra.poc.creditcard.income.domain.IncomeVerificationResult;

import java.util.UUID;

public interface IncomeVerificationQueryService {
    IncomeVerificationResult getById(UUID id);
    IncomeVerificationResult getByApplicationId(UUID applicationId);
}
