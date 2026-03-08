package me.anichakra.poc.creditcard.credit.service;

import me.anichakra.poc.creditcard.credit.domain.CreditDecision;

import java.util.UUID;

public interface CreditDecisionQueryService {
    CreditDecision getById(UUID id);
    CreditDecision getByApplicationId(UUID applicationId);
}
