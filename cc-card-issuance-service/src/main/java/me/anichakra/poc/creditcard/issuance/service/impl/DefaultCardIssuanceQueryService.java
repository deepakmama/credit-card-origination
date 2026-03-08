package me.anichakra.poc.creditcard.issuance.service.impl;

import me.anichakra.poc.creditcard.issuance.domain.IssuedCard;
import me.anichakra.poc.creditcard.issuance.repo.IssuedCardRepository;
import me.anichakra.poc.creditcard.issuance.service.CardIssuanceQueryService;
import me.anichakra.poc.pilot.framework.annotation.QueryService;

import javax.inject.Inject;
import java.util.UUID;

@QueryService
public class DefaultCardIssuanceQueryService implements CardIssuanceQueryService {

    @Inject
    private IssuedCardRepository issuedCardRepository;

    @Override
    public IssuedCard getById(UUID id) {
        return issuedCardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("IssuedCard not found: " + id));
    }

    @Override
    public IssuedCard getByApplicationId(UUID applicationId) {
        return issuedCardRepository.findByApplicationId(applicationId)
                .orElseThrow(() -> new RuntimeException("IssuedCard not found for application: " + applicationId));
    }
}
