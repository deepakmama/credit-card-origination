package me.anichakra.poc.creditcard.application.service.impl;

import me.anichakra.poc.creditcard.application.domain.SpendControl;
import me.anichakra.poc.creditcard.application.repo.SpendControlRepository;
import me.anichakra.poc.creditcard.application.service.SpendControlService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@CommandService
public class DefaultSpendControlService implements SpendControlService {

    @Inject
    private SpendControlRepository spendControlRepository;

    @Override
    public List<SpendControl> getByApplicationId(UUID applicationId) {
        return spendControlRepository.findByApplicationId(applicationId);
    }

    @Override
    public List<SpendControl> saveAll(UUID applicationId, List<SpendControl> controls) {
        // Delete existing controls for this application then save new batch
        spendControlRepository.deleteByApplicationId(applicationId);
        controls.forEach(c -> c.setApplicationId(applicationId));
        return spendControlRepository.saveAll(controls);
    }
}
