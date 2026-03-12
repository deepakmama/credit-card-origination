package me.anichakra.poc.creditcard.application.service.impl;

import me.anichakra.poc.creditcard.application.domain.*;
import me.anichakra.poc.creditcard.application.repo.CardApplicationRepository;
import me.anichakra.poc.creditcard.application.service.AuditEventService;
import me.anichakra.poc.creditcard.application.service.ManualReviewService;
import me.anichakra.poc.creditcard.application.service.ReengagementCampaignService;
import me.anichakra.poc.pilot.framework.annotation.ApplicationService;
import me.anichakra.poc.pilot.framework.rest.api.PostConsumer;

import javax.inject.Inject;
import javax.inject.Named;
import java.util.UUID;

@ApplicationService
public class DefaultManualReviewService implements ManualReviewService {

    @Inject
    private CardApplicationRepository cardApplicationRepository;

    @Inject
    @Named("cc-card-issuance")
    private PostConsumer<CardApplicationInput, IssuedCard> issuanceConsumer;

    @Inject
    private AuditEventService auditEventService;

    @Inject
    private ReengagementCampaignService reengagementCampaignService;

    @Override
    public CardApplication approve(UUID applicationId, ManualReviewApproveRequest request) {
        CardApplication app = cardApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new IllegalArgumentException("Application not found: " + applicationId));

        if (!ApplicationStatus.MANUAL_REVIEW.equals(app.getStatus())) {
            throw new IllegalStateException("Application is not in MANUAL_REVIEW status: " + app.getStatus());
        }

        // Set underwriter decision
        app.setDecisionType("APPROVED");
        app.setApprovedCreditLimit(request.getApprovedCreditLimit());
        app.setApr(request.getApr());
        if (request.getNotes() != null) {
            app.setDecisionReason("Underwriter approved: " + request.getNotes());
        }

        // Build input for issuance — skip income verification
        CardApplicationInput input = buildInput(app);
        input.setApprovedCreditLimit(request.getApprovedCreditLimit());
        input.setApr(request.getApr());

        // Call card issuance directly
        IssuedCard issuedCard = issuanceConsumer.consume(input);
        applyIssuedCard(app, issuedCard);

        app.setStatus(ApplicationStatus.CARD_ISSUED);
        CardApplication saved = cardApplicationRepository.saveAndFlush(app);

        auditEventService.log(saved.getId(), "MANUAL_OVERRIDE",
                ApplicationStatus.MANUAL_REVIEW.name(), ApplicationStatus.CARD_ISSUED.name(),
                "UNDERWRITER", "Manual approval: " + request.getNotes(), null);

        return saved;
    }

    @Override
    public CardApplication deny(UUID applicationId, ManualReviewDenyRequest request) {
        CardApplication app = cardApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new IllegalArgumentException("Application not found: " + applicationId));

        if (!ApplicationStatus.MANUAL_REVIEW.equals(app.getStatus())) {
            throw new IllegalStateException("Application is not in MANUAL_REVIEW status: " + app.getStatus());
        }

        app.setDecisionType("DENIED");
        app.setDecisionReason(request.getReason()
                + (request.getNotes() != null ? ": " + request.getNotes() : ""));
        app.setStatus(ApplicationStatus.DENIED);

        CardApplication saved = cardApplicationRepository.saveAndFlush(app);

        auditEventService.log(saved.getId(), "MANUAL_OVERRIDE",
                ApplicationStatus.MANUAL_REVIEW.name(), ApplicationStatus.DENIED.name(),
                "UNDERWRITER", "Manual denial: " + request.getReason(), request.getNotes());

        reengagementCampaignService.createForDeniedApplication(saved);

        return saved;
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
        }
        return input;
    }

    private void applyIssuedCard(CardApplication app, IssuedCard r) {
        if (r.getId() != null) app.setIssuedCardId(r.getId().toString());
        app.setMaskedCardNumber(r.getCardAccountNumber());
        app.setVirtualCardNumber(r.getVirtualCardNumber());
        app.setCreditLimit(r.getCreditLimit());
        app.setFinalApr(r.getApr());
        app.setCardNetwork(r.getCardNetwork());
        app.setActivationStatus(r.getActivationStatus());
    }
}
