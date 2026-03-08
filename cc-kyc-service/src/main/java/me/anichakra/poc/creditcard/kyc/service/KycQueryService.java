package me.anichakra.poc.creditcard.kyc.service;

import me.anichakra.poc.creditcard.kyc.domain.KycResult;

import java.util.UUID;

public interface KycQueryService {
    KycResult getById(UUID id);
    KycResult getByApplicationId(UUID applicationId);
}
