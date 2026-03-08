package me.anichakra.poc.creditcard.application.service.impl;

import me.anichakra.poc.creditcard.application.domain.ApplicationStatus;
import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.repo.CardApplicationRepository;
import me.anichakra.poc.creditcard.application.service.CardApplicationCommandService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;

import javax.inject.Inject;
import java.util.UUID;

@CommandService
public class DefaultCardApplicationCommandService implements CardApplicationCommandService {

    @Inject
    private CardApplicationRepository cardApplicationRepository;

    @Override
    public CardApplication submit(CardApplication cardApplication) {
        cardApplication.setStatus(ApplicationStatus.SUBMITTED);
        return cardApplicationRepository.saveAndFlush(cardApplication);
    }

    @Override
    public CardApplication updateStatus(UUID id, ApplicationStatus status) {
        CardApplication application = cardApplicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("CardApplication not found: " + id));
        application.setStatus(status);
        return cardApplicationRepository.saveAndFlush(application);
    }
}
