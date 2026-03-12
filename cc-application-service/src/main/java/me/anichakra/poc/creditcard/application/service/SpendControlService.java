package me.anichakra.poc.creditcard.application.service;

import me.anichakra.poc.creditcard.application.domain.SpendControl;

import java.util.List;
import java.util.UUID;

public interface SpendControlService {
    List<SpendControl> getByApplicationId(UUID applicationId);
    List<SpendControl> saveAll(UUID applicationId, List<SpendControl> controls);
}
