package me.anichakra.poc.creditcard.issuance.service.impl;

import me.anichakra.poc.creditcard.issuance.domain.CardApplicationInput;
import me.anichakra.poc.creditcard.issuance.domain.IssuedCard;
import me.anichakra.poc.creditcard.issuance.repo.IssuedCardRepository;
import me.anichakra.poc.creditcard.issuance.service.CardIssuanceCommandService;
import me.anichakra.poc.creditcard.issuance.service.CardIssuanceSimulatorService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;

import javax.inject.Inject;

@CommandService
public class DefaultCardIssuanceCommandService implements CardIssuanceCommandService {

    @Inject
    private CardIssuanceSimulatorService cardIssuanceSimulatorService;

    @Inject
    private IssuedCardRepository issuedCardRepository;

    @Override
    public IssuedCard issue(CardApplicationInput input) {
        String appId = input.getApplicationId().toString();

        IssuedCard card = new IssuedCard();
        card.setApplicationId(input.getApplicationId());
        card.setCardAccountNumber(cardIssuanceSimulatorService.generateMaskedCardNumber(appId));
        card.setVirtualCardNumber(cardIssuanceSimulatorService.generateVirtualCardNumber(appId));
        card.setCreditLimit(input.getApprovedCreditLimit());
        card.setApr(input.getApr());
        card.setCardType(input.getCardType());
        card.setCardNetwork(cardIssuanceSimulatorService.getCardNetwork(input.getCardType()));
        card.setBillingCycleDay(cardIssuanceSimulatorService.getBillingCycleDay(appId));
        card.setActivationStatus("PENDING");

        return issuedCardRepository.saveAndFlush(card);
    }
}
