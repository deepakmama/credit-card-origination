package me.anichakra.poc.creditcard.application.service;

import me.anichakra.poc.creditcard.application.domain.SystemConfiguration;
import me.anichakra.poc.creditcard.application.domain.SystemConfigurationUpdateRequest;

import java.util.List;

public interface SystemConfigurationService {
    List<SystemConfiguration> getAll();
    List<SystemConfiguration> getByCategory(String category);
    SystemConfiguration getByKey(String key);
    SystemConfiguration update(String key, SystemConfigurationUpdateRequest request);
    List<SystemConfiguration> bulkUpdate(SystemConfigurationUpdateRequest.BulkRequest request);
    SystemConfiguration resetToDefault(String key);
}
