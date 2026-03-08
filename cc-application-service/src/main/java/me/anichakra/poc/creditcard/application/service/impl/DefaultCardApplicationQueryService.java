package me.anichakra.poc.creditcard.application.service.impl;

import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.repo.CardApplicationRepository;
import me.anichakra.poc.creditcard.application.service.CardApplicationQueryService;
import me.anichakra.poc.pilot.framework.annotation.QueryService;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@QueryService
public class DefaultCardApplicationQueryService implements CardApplicationQueryService {

    @Inject
    private CardApplicationRepository cardApplicationRepository;

    @Override
    public CardApplication getById(UUID id) {
        return cardApplicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("CardApplication not found: " + id));
    }

    @Override
    public List<CardApplication> getAll() {
        return cardApplicationRepository.findAll();
    }
}
