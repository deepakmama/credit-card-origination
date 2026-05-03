package me.anichakra.poc.creditcard.application.service;

import me.anichakra.poc.creditcard.application.domain.ConfigChangeRequest;
import me.anichakra.poc.creditcard.application.domain.ConfigChangeRequestAction;
import me.anichakra.poc.creditcard.application.domain.ConfigChangeSubmitRequest;

import java.util.List;
import java.util.UUID;

public interface ConfigChangeRequestService {
    ConfigChangeRequest submit(String configKey, ConfigChangeSubmitRequest request);
    ConfigChangeRequest approve(UUID requestId, ConfigChangeRequestAction action);
    ConfigChangeRequest reject(UUID requestId, ConfigChangeRequestAction action);
    ConfigChangeRequest publish(UUID requestId, String publishedBy);
    List<ConfigChangeRequest> publishAll(String publishedBy);
    List<ConfigChangeRequest> getAll();
    List<ConfigChangeRequest> getByStatus(String status);
}
