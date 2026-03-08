package me.anichakra.poc.creditcard.issuance.service;

import me.anichakra.poc.creditcard.issuance.domain.IssuedCard;

import java.util.UUID;

public interface CardIssuanceQueryService {
    IssuedCard getById(UUID id);
    IssuedCard getByApplicationId(UUID applicationId);
}
