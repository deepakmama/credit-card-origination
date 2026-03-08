package me.anichakra.poc.creditcard.fraud.service;

import me.anichakra.poc.creditcard.fraud.domain.FraudResult;

import java.util.UUID;

public interface FraudQueryService {
    FraudResult getById(UUID id);
    FraudResult getByApplicationId(UUID applicationId);
}
