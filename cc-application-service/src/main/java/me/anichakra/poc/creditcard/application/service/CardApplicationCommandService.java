package me.anichakra.poc.creditcard.application.service;

import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.domain.ApplicationStatus;

import java.util.UUID;

public interface CardApplicationCommandService {
    CardApplication submit(CardApplication cardApplication);
    CardApplication updateStatus(UUID id, ApplicationStatus status);
}
