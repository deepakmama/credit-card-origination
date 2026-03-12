package me.anichakra.poc.creditcard.application.service;

import me.anichakra.poc.creditcard.application.domain.*;

import java.util.List;
import java.util.UUID;

public interface AbTestService {
    AbTestExperiment createExperiment(AbTestExperiment experiment);
    AbTestVariant addVariant(UUID experimentId, AbTestVariant variant);
    AbTestExperiment activate(UUID experimentId);
    AbTestExperiment pause(UUID experimentId);
    AbTestExperiment complete(UUID experimentId);
    void assignVariant(UUID appId, CardApplication app);
    void recordOutcome(UUID appId, String outcome);
    AbTestResultSummary getResults(UUID experimentId);
    List<AbTestExperiment> getAllExperiments();
    AbTestExperiment getExperiment(UUID experimentId);
}
