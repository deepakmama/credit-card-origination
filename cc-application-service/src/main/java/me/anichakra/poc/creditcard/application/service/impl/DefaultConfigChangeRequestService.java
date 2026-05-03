package me.anichakra.poc.creditcard.application.service.impl;

import me.anichakra.poc.creditcard.application.domain.ConfigChangeRequest;
import me.anichakra.poc.creditcard.application.domain.ConfigChangeRequestAction;
import me.anichakra.poc.creditcard.application.domain.ConfigChangeSubmitRequest;
import me.anichakra.poc.creditcard.application.domain.SystemConfiguration;
import me.anichakra.poc.creditcard.application.repo.ConfigChangeRequestRepository;
import me.anichakra.poc.creditcard.application.repo.SystemConfigurationRepository;
import me.anichakra.poc.creditcard.application.service.ConfigChangeRequestService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;

import javax.inject.Inject;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@CommandService
public class DefaultConfigChangeRequestService implements ConfigChangeRequestService {

    @Inject
    private ConfigChangeRequestRepository configChangeRequestRepository;

    @Inject
    private SystemConfigurationRepository systemConfigurationRepository;

    @Override
    public ConfigChangeRequest submit(String configKey, ConfigChangeSubmitRequest request) {
        // Reject if a PENDING_APPROVAL change already exists for this key
        if (configChangeRequestRepository.existsByConfigKeyAndStatus(configKey, "PENDING_APPROVAL")) {
            throw new RuntimeException(
                "A pending change request already exists for: " + configKey + ". Resolve it before proposing a new change.");
        }

        SystemConfiguration cfg = systemConfigurationRepository.findByConfigKey(configKey)
                .orElseThrow(() -> new IllegalArgumentException("Configuration not found: " + configKey));

        if (cfg.getConfigValue().equals(request.getProposedValue())) {
            throw new RuntimeException("Proposed value is the same as the current value — no change needed.");
        }

        ConfigChangeRequest req = new ConfigChangeRequest();
        req.setConfigKey(configKey);
        req.setCategory(cfg.getCategory());
        req.setDataType(cfg.getDataType());
        req.setDescription(cfg.getDescription());
        req.setPreviousValue(cfg.getConfigValue());
        req.setProposedValue(request.getProposedValue());
        req.setRequestedBy(request.getRequestedBy() != null ? request.getRequestedBy() : "INTERNAL_USER");
        req.setStatus("PENDING_APPROVAL");
        if (request.getJustification() != null) {
            req.setReviewComments(request.getJustification());
        }
        return configChangeRequestRepository.saveAndFlush(req);
    }

    @Override
    public ConfigChangeRequest approve(UUID requestId, ConfigChangeRequestAction action) {
        ConfigChangeRequest req = getRequest(requestId);
        validateStatus(req, "PENDING_APPROVAL", "approve");

        req.setStatus("APPROVED");
        req.setReviewedBy(action.getActor() != null ? action.getActor() : "APPROVER");
        req.setReviewedAt(LocalDateTime.now());
        if (action.getComments() != null) {
            req.setReviewComments(action.getComments());
        }
        return configChangeRequestRepository.saveAndFlush(req);
    }

    @Override
    public ConfigChangeRequest reject(UUID requestId, ConfigChangeRequestAction action) {
        ConfigChangeRequest req = getRequest(requestId);
        validateStatus(req, "PENDING_APPROVAL", "reject");

        if (action.getComments() == null || action.getComments().isBlank()) {
            throw new IllegalArgumentException("A reason is required when rejecting a change request.");
        }

        req.setStatus("REJECTED");
        req.setReviewedBy(action.getActor() != null ? action.getActor() : "APPROVER");
        req.setReviewedAt(LocalDateTime.now());
        req.setReviewComments(action.getComments());
        return configChangeRequestRepository.saveAndFlush(req);
    }

    @Override
    public ConfigChangeRequest publish(UUID requestId, String publishedBy) {
        ConfigChangeRequest req = getRequest(requestId);
        validateStatus(req, "APPROVED", "publish");

        // Apply the change to the live configuration
        SystemConfiguration cfg = systemConfigurationRepository.findByConfigKey(req.getConfigKey())
                .orElseThrow(() -> new IllegalArgumentException("Configuration not found: " + req.getConfigKey()));
        cfg.setConfigValue(req.getProposedValue());
        cfg.setLastModifiedBy(publishedBy != null ? publishedBy : req.getRequestedBy());
        systemConfigurationRepository.saveAndFlush(cfg);

        // Mark request as published
        req.setStatus("PUBLISHED");
        req.setPublishedBy(publishedBy != null ? publishedBy : req.getRequestedBy());
        req.setPublishedAt(LocalDateTime.now());
        return configChangeRequestRepository.saveAndFlush(req);
    }

    @Override
    public List<ConfigChangeRequest> publishAll(String publishedBy) {
        List<ConfigChangeRequest> approved = configChangeRequestRepository.findByStatusOrderByRequestedAtDesc("APPROVED");
        return approved.stream()
                .map(r -> publish(r.getId(), publishedBy))
                .collect(Collectors.toList());
    }

    @Override
    public List<ConfigChangeRequest> getAll() {
        return configChangeRequestRepository.findAllByOrderByRequestedAtDesc();
    }

    @Override
    public List<ConfigChangeRequest> getByStatus(String status) {
        return configChangeRequestRepository.findByStatusOrderByRequestedAtDesc(status);
    }

    private ConfigChangeRequest getRequest(UUID requestId) {
        return configChangeRequestRepository.findById(requestId)
                .orElseThrow(() -> new IllegalArgumentException("Change request not found: " + requestId));
    }

    private void validateStatus(ConfigChangeRequest req, String expectedStatus, String action) {
        if (!req.getStatus().equals(expectedStatus)) {
            throw new RuntimeException(
                "Cannot " + action + " a request with status: " + req.getStatus() +
                ". Expected: " + expectedStatus);
        }
    }
}
