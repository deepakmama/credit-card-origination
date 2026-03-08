package me.anichakra.poc.creditcard.application.service.impl;

import me.anichakra.poc.creditcard.application.domain.*;
import me.anichakra.poc.creditcard.application.repo.CardApplicationRepository;
import me.anichakra.poc.creditcard.application.service.PipelineOrchestrationService;
import me.anichakra.poc.pilot.framework.annotation.ApplicationService;
import me.anichakra.poc.pilot.framework.rest.api.PostConsumer;

import javax.inject.Inject;
import javax.inject.Named;
import java.util.UUID;

@ApplicationService
public class DefaultPipelineOrchestrationService implements PipelineOrchestrationService {

    @Inject
    @Named("cc-kyc")
    private PostConsumer<CardApplicationInput, KycResult> kycConsumer;

    @Inject
    @Named("cc-fraud")
    private PostConsumer<CardApplicationInput, FraudResult> fraudConsumer;

    @Inject
    @Named("cc-credit-decision")
    private PostConsumer<CardApplicationInput, CreditDecision> creditConsumer;

    @Inject
    @Named("cc-income-verification")
    private PostConsumer<CardApplicationInput, IncomeVerificationResult> incomeConsumer;

    @Inject
    @Named("cc-card-issuance")
    private PostConsumer<CardApplicationInput, IssuedCard> issuanceConsumer;

    @Inject
    private CardApplicationRepository cardApplicationRepository;

    @Override
    public CardApplication orchestrate(CardApplication cardApplication) {
        if (cardApplication.getId() == null) {
            cardApplication.setStatus(ApplicationStatus.SUBMITTED);
            cardApplication = cardApplicationRepository.saveAndFlush(cardApplication);
        }

        final UUID entityId = cardApplication.getId();
        cardApplication = cardApplicationRepository.findById(entityId)
                .orElseThrow(() -> new IllegalStateException("Application not found: " + entityId));

        CardApplicationInput input = buildInput(cardApplication);

        // Step 1: KYC
        cardApplication.setStatus(ApplicationStatus.KYC_REVIEW);
        cardApplicationRepository.saveAndFlush(cardApplication);

        KycResult kycResult = kycConsumer.consume(input);
        applyKycResult(cardApplication, kycResult);

        if (Boolean.FALSE.equals(kycResult.getIdentityVerified()) || Boolean.TRUE.equals(kycResult.getWatchlistMatch())) {
            cardApplication.setStatus(ApplicationStatus.DENIED);
            return cardApplicationRepository.saveAndFlush(cardApplication);
        }

        // Step 2: Fraud Screening
        input.setKycRiskLevel(kycResult.getRiskLevel());
        cardApplication.setStatus(ApplicationStatus.FRAUD_SCREENING);
        cardApplicationRepository.saveAndFlush(cardApplication);

        FraudResult fraudResult = fraudConsumer.consume(input);
        applyFraudResult(cardApplication, fraudResult);

        if (fraudResult.getFraudScore() != null && fraudResult.getFraudScore() > 80) {
            cardApplication.setStatus(ApplicationStatus.DENIED);
            return cardApplicationRepository.saveAndFlush(cardApplication);
        }

        // Step 3: Credit Decisioning
        input.setFraudScore(fraudResult.getFraudScore());
        input.setFraudRecommendation(fraudResult.getRecommendation());
        cardApplication.setStatus(ApplicationStatus.CREDIT_REVIEW);
        cardApplicationRepository.saveAndFlush(cardApplication);

        CreditDecision creditDecision = creditConsumer.consume(input);
        applyCreditDecision(cardApplication, creditDecision);

        if ("DENIED".equals(creditDecision.getDecisionType())) {
            cardApplication.setStatus(ApplicationStatus.DENIED);
            return cardApplicationRepository.saveAndFlush(cardApplication);
        }
        if ("MANUAL_REVIEW".equals(creditDecision.getDecisionType())) {
            cardApplication.setStatus(ApplicationStatus.MANUAL_REVIEW);
            return cardApplicationRepository.saveAndFlush(cardApplication);
        }

        // Step 4: Income Verification
        input.setCreditScore(creditDecision.getCreditScore());
        input.setApprovedCreditLimit(creditDecision.getApprovedCreditLimit());
        input.setApr(creditDecision.getApr());
        cardApplication.setStatus(ApplicationStatus.INCOME_VERIFICATION);
        cardApplicationRepository.saveAndFlush(cardApplication);

        IncomeVerificationResult incomeResult = incomeConsumer.consume(input);
        applyIncomeResult(cardApplication, incomeResult);

        if ("DECLINE".equals(incomeResult.getRecommendation())) {
            cardApplication.setStatus(ApplicationStatus.DENIED);
            return cardApplicationRepository.saveAndFlush(cardApplication);
        }
        if ("MANUAL_REVIEW".equals(incomeResult.getRecommendation())) {
            cardApplication.setStatus(ApplicationStatus.MANUAL_REVIEW);
            return cardApplicationRepository.saveAndFlush(cardApplication);
        }

        // Step 5: Card Issuance
        IssuedCard issuedCard = issuanceConsumer.consume(input);
        applyIssuedCard(cardApplication, issuedCard);
        cardApplication.setStatus(ApplicationStatus.CARD_ISSUED);

        return cardApplicationRepository.saveAndFlush(cardApplication);
    }

    @Override
    public CardApplication reprocess(UUID id, ReprocessRequest request) {
        CardApplication app = cardApplicationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("CardApplication not found: " + id));

        if (!ApplicationStatus.MANUAL_REVIEW.equals(app.getStatus())
                && !ApplicationStatus.DENIED.equals(app.getStatus())) {
            throw new IllegalStateException("Only MANUAL_REVIEW or DENIED applications can be reprocessed");
        }

        if (request.getSsn() != null && app.getApplicant() != null) {
            app.getApplicant().setSsn(request.getSsn());
        }

        // Clear all previous pipeline results
        app.setKycResultId(null); app.setKycVerified(null); app.setKycRiskLevel(null); app.setKycRiskReason(null);
        app.setFraudResultId(null); app.setFraudScore(null); app.setFraudRecommendation(null);
        app.setCreditDecisionId(null); app.setCreditScore(null); app.setDti(null);
        app.setApprovedCreditLimit(null); app.setApr(null); app.setDecisionType(null); app.setDecisionReason(null);
        app.setIncomeVerificationId(null); app.setCashflowScore(null); app.setMonthlyIncome(null); app.setIncomeVerified(null);
        app.setIssuedCardId(null); app.setMaskedCardNumber(null); app.setCreditLimit(null);
        app.setFinalApr(null); app.setCardNetwork(null); app.setActivationStatus(null);

        cardApplicationRepository.saveAndFlush(app);
        return orchestrate(app);
    }

    private CardApplicationInput buildInput(CardApplication app) {
        CardApplicationInput input = new CardApplicationInput();
        input.setApplicationId(app.getId());
        if (app.getApplicant() != null) {
            Applicant a = app.getApplicant();
            input.setFirstName(a.getFirstName());
            input.setLastName(a.getLastName());
            input.setSsn(a.getSsn());
            input.setDob(a.getDob());
            input.setEmail(a.getEmail());
            input.setPhone(a.getPhone());
            input.setAddress(a.getAddress());
            if (a.getEmploymentType() != null) input.setEmploymentType(a.getEmploymentType().name());
            input.setEmployerName(a.getEmployerName());
            input.setAnnualIncome(a.getAnnualIncome());
            input.setMonthlyHousingPayment(a.getMonthlyHousingPayment());
            input.setExistingBankRelationship(a.getExistingBankRelationship());
        }
        if (app.getCardRequest() != null) {
            CardRequest cr = app.getCardRequest();
            if (cr.getCardType() != null) input.setCardType(cr.getCardType().name());
            input.setRequestedCreditLimit(cr.getRequestedCreditLimit());
            input.setBalanceTransferAmount(cr.getBalanceTransferAmount());
            input.setBalanceTransferBank(cr.getBalanceTransferBank());
        }
        return input;
    }

    private void applyKycResult(CardApplication app, KycResult r) {
        if (r.getId() != null) app.setKycResultId(r.getId().toString());
        app.setKycVerified(r.getIdentityVerified());
        app.setKycRiskLevel(r.getRiskLevel());
        app.setKycRiskReason(r.getRiskReason());
    }

    private void applyFraudResult(CardApplication app, FraudResult r) {
        if (r.getId() != null) app.setFraudResultId(r.getId().toString());
        app.setFraudScore(r.getFraudScore());
        app.setFraudRecommendation(r.getRecommendation());
    }

    private void applyCreditDecision(CardApplication app, CreditDecision r) {
        if (r.getId() != null) app.setCreditDecisionId(r.getId().toString());
        app.setCreditScore(r.getCreditScore());
        app.setDti(r.getDti());
        app.setApprovedCreditLimit(r.getApprovedCreditLimit());
        app.setApr(r.getApr());
        app.setDecisionType(r.getDecisionType());
        app.setDecisionReason(r.getDecisionReason());
    }

    private void applyIncomeResult(CardApplication app, IncomeVerificationResult r) {
        if (r.getId() != null) app.setIncomeVerificationId(r.getId().toString());
        app.setCashflowScore(r.getCashflowScore());
        app.setMonthlyIncome(r.getMonthlyIncome());
        app.setIncomeVerified(r.getIncomeVerified());
    }

    private void applyIssuedCard(CardApplication app, IssuedCard r) {
        if (r.getId() != null) app.setIssuedCardId(r.getId().toString());
        app.setMaskedCardNumber(r.getCardAccountNumber());
        app.setCreditLimit(r.getCreditLimit());
        app.setFinalApr(r.getApr());
        app.setCardNetwork(r.getCardNetwork());
        app.setActivationStatus(r.getActivationStatus());
    }
}
