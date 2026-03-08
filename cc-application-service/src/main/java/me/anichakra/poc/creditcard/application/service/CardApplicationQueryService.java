package me.anichakra.poc.creditcard.application.service;

import me.anichakra.poc.creditcard.application.domain.CardApplication;

import java.util.List;
import java.util.UUID;

public interface CardApplicationQueryService {
    CardApplication getById(UUID id);
    List<CardApplication> getAll();
}
