package me.anichakra.poc.creditcard.application.service.impl;

import me.anichakra.poc.creditcard.application.domain.ApplicationDocument;
import me.anichakra.poc.creditcard.application.repo.ApplicationDocumentRepository;
import me.anichakra.poc.creditcard.application.service.DocumentQueryService;
import me.anichakra.poc.pilot.framework.annotation.QueryService;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@QueryService
public class DefaultDocumentQueryService implements DocumentQueryService {

    @Inject
    private ApplicationDocumentRepository applicationDocumentRepository;

    @Override
    public List<ApplicationDocument> getDocuments(UUID applicationId) {
        return applicationDocumentRepository.findByApplicationId(applicationId);
    }

    @Override
    public ApplicationDocument getById(UUID id) {
        return applicationDocumentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found: " + id));
    }
}
