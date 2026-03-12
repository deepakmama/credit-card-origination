package me.anichakra.poc.creditcard.application.service.impl;

import me.anichakra.poc.creditcard.application.domain.*;
import me.anichakra.poc.creditcard.application.repo.*;
import me.anichakra.poc.creditcard.application.service.AbTestService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;

import javax.inject.Inject;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@CommandService
public class DefaultAbTestService implements AbTestService {

    @Inject
    private AbTestExperimentRepository experimentRepository;

    @Inject
    private AbTestVariantRepository variantRepository;

    @Inject
    private AbTestAssignmentRepository assignmentRepository;

    @Inject
    private CardApplicationRepository cardApplicationRepository;

    @Override
    public AbTestExperiment createExperiment(AbTestExperiment experiment) {
        experiment.setStatus("DRAFT");
        return experimentRepository.saveAndFlush(experiment);
    }

    @Override
    public AbTestVariant addVariant(UUID experimentId, AbTestVariant variant) {
        experimentRepository.findById(experimentId)
                .orElseThrow(() -> new IllegalArgumentException("Experiment not found: " + experimentId));
        variant.setExperimentId(experimentId);
        return variantRepository.saveAndFlush(variant);
    }

    @Override
    public AbTestExperiment activate(UUID experimentId) {
        AbTestExperiment experiment = experimentRepository.findById(experimentId)
                .orElseThrow(() -> new IllegalArgumentException("Experiment not found: " + experimentId));

        List<AbTestVariant> variants = variantRepository.findByExperimentId(experimentId);
        int totalAllocation = variants.stream()
                .mapToInt(v -> v.getAllocationPercent() != null ? v.getAllocationPercent() : 0)
                .sum();

        if (totalAllocation != 100) {
            throw new IllegalStateException("Variant allocation percents must sum to 100, but sum is: " + totalAllocation);
        }

        experiment.setStatus("ACTIVE");
        experiment.setStartDate(LocalDateTime.now());
        return experimentRepository.saveAndFlush(experiment);
    }

    @Override
    public AbTestExperiment pause(UUID experimentId) {
        AbTestExperiment experiment = experimentRepository.findById(experimentId)
                .orElseThrow(() -> new IllegalArgumentException("Experiment not found: " + experimentId));
        experiment.setStatus("PAUSED");
        return experimentRepository.saveAndFlush(experiment);
    }

    @Override
    public AbTestExperiment complete(UUID experimentId) {
        AbTestExperiment experiment = experimentRepository.findById(experimentId)
                .orElseThrow(() -> new IllegalArgumentException("Experiment not found: " + experimentId));
        experiment.setStatus("COMPLETED");
        experiment.setEndDate(LocalDateTime.now());
        return experimentRepository.saveAndFlush(experiment);
    }

    @Override
    public void assignVariant(UUID appId, CardApplication app) {
        List<AbTestExperiment> activeExperiments = experimentRepository.findByStatus("ACTIVE");
        if (activeExperiments.isEmpty()) return;

        // Filter matching experiments
        AbTestExperiment matched = null;
        for (AbTestExperiment exp : activeExperiments) {
            if (matchesExperiment(exp, app)) {
                matched = exp;
                break;
            }
        }

        if (matched == null) return;

        List<AbTestVariant> variants = variantRepository.findByExperimentId(matched.getId());
        if (variants.isEmpty()) return;

        // Weighted random selection
        int rand = new Random().nextInt(100);
        int cumulative = 0;
        AbTestVariant selected = null;
        for (AbTestVariant variant : variants) {
            cumulative += (variant.getAllocationPercent() != null ? variant.getAllocationPercent() : 0);
            if (rand < cumulative) {
                selected = variant;
                break;
            }
        }
        if (selected == null) {
            selected = variants.get(variants.size() - 1);
        }

        AbTestAssignment assignment = new AbTestAssignment();
        assignment.setExperimentId(matched.getId());
        assignment.setVariantId(selected.getId());
        assignment.setApplicationId(appId);
        assignment.setAssignedAt(LocalDateTime.now());
        assignmentRepository.saveAndFlush(assignment);

        app.setAbTestExperimentId(matched.getId());
        app.setAbTestVariantId(selected.getId());
        cardApplicationRepository.saveAndFlush(app);
    }

    @Override
    public void recordOutcome(UUID appId, String outcome) {
        Optional<AbTestAssignment> opt = assignmentRepository.findByApplicationId(appId);
        if (opt.isEmpty()) return;

        AbTestAssignment assignment = opt.get();
        assignment.setOutcome(outcome);
        assignment.setOutcomeRecordedAt(LocalDateTime.now());
        assignmentRepository.saveAndFlush(assignment);
    }

    @Override
    public AbTestResultSummary getResults(UUID experimentId) {
        AbTestExperiment experiment = experimentRepository.findById(experimentId)
                .orElseThrow(() -> new IllegalArgumentException("Experiment not found: " + experimentId));

        List<AbTestVariant> variants = variantRepository.findByExperimentId(experimentId);
        List<AbTestAssignment> assignments = assignmentRepository.findByExperimentId(experimentId);

        AbTestResultSummary summary = new AbTestResultSummary();
        summary.setExperimentId(experimentId);
        summary.setExperimentName(experiment.getName());
        summary.setStatus(experiment.getStatus());

        List<AbTestResultSummary.VariantResult> variantResults = variants.stream().map(v -> {
            List<AbTestAssignment> variantAssignments = assignments.stream()
                    .filter(a -> v.getId().equals(a.getVariantId()))
                    .collect(Collectors.toList());

            AbTestResultSummary.VariantResult vr = new AbTestResultSummary.VariantResult();
            vr.setVariantId(v.getId());
            vr.setVariantName(v.getVariantName());
            vr.setAllocationPercent(v.getAllocationPercent());
            vr.setTotalAssigned(variantAssignments.size());
            vr.setCardIssued(variantAssignments.stream().filter(a -> "CARD_ISSUED".equals(a.getOutcome())).count());
            vr.setDenied(variantAssignments.stream().filter(a -> "DENIED".equals(a.getOutcome())).count());
            vr.setManualReview(variantAssignments.stream().filter(a -> "MANUAL_REVIEW".equals(a.getOutcome())).count());
            vr.setConversionRate(variantAssignments.isEmpty() ? 0.0 :
                    (double) vr.getCardIssued() / variantAssignments.size() * 100.0);
            return vr;
        }).collect(Collectors.toList());

        summary.setVariants(variantResults);
        return summary;
    }

    @Override
    public List<AbTestExperiment> getAllExperiments() {
        return experimentRepository.findAll();
    }

    @Override
    public AbTestExperiment getExperiment(UUID experimentId) {
        return experimentRepository.findById(experimentId)
                .orElseThrow(() -> new IllegalArgumentException("Experiment not found: " + experimentId));
    }

    private boolean matchesExperiment(AbTestExperiment exp, CardApplication app) {
        // Check card type
        if (exp.getTargetCardTypes() != null && !exp.getTargetCardTypes().isEmpty()) {
            String appCardType = app.getCardRequest() != null && app.getCardRequest().getCardType() != null
                    ? app.getCardRequest().getCardType().name() : null;
            if (appCardType == null) return false;
            List<String> targetTypes = Arrays.asList(exp.getTargetCardTypes().split(","));
            if (!targetTypes.contains(appCardType.trim())) return false;
        }

        // Check income range
        if (app.getApplicant() != null && app.getApplicant().getAnnualIncome() != null) {
            if (exp.getTargetMinIncome() != null &&
                    app.getApplicant().getAnnualIncome().compareTo(exp.getTargetMinIncome()) < 0) return false;
            if (exp.getTargetMaxIncome() != null &&
                    app.getApplicant().getAnnualIncome().compareTo(exp.getTargetMaxIncome()) > 0) return false;
        }

        // Check employment types
        if (exp.getTargetEmploymentTypes() != null && !exp.getTargetEmploymentTypes().isEmpty()) {
            String appEmpType = app.getApplicant() != null && app.getApplicant().getEmploymentType() != null
                    ? app.getApplicant().getEmploymentType().name() : null;
            if (appEmpType == null) return false;
            List<String> targetTypes = Arrays.asList(exp.getTargetEmploymentTypes().split(","));
            if (!targetTypes.contains(appEmpType.trim())) return false;
        }

        // Check bank relationship
        if (Boolean.TRUE.equals(exp.getTargetExistingBankOnly())) {
            if (app.getApplicant() == null || !Boolean.TRUE.equals(app.getApplicant().getExistingBankRelationship())) {
                return false;
            }
        }

        return true;
    }
}
