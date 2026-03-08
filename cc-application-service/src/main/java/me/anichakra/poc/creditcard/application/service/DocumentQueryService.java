package me.anichakra.poc.creditcard.application.service;

import me.anichakra.poc.creditcard.application.domain.ApplicationDocument;

import java.util.List;
import java.util.UUID;

public interface DocumentQueryService {
    List<ApplicationDocument> getDocuments(UUID applicationId);
    ApplicationDocument getById(UUID id);
}
