package me.anichakra.poc.creditcard.application.service;

import me.anichakra.poc.creditcard.application.domain.CardApplication;

import java.util.UUID;

public interface CardActivationService {
    CardApplication activate(UUID applicationId);
}
