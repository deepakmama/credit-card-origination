package me.anichakra.poc.creditcard.application.service.impl;

import me.anichakra.poc.creditcard.application.domain.ApplicationStatus;
import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.repo.CardApplicationRepository;
import me.anichakra.poc.creditcard.application.service.AuditEventService;
import me.anichakra.poc.creditcard.application.service.CardActivationService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;

import javax.inject.Inject;
import java.time.LocalDateTime;
import java.util.UUID;

@CommandService
public class DefaultCardActivationService implements CardActivationService {

    @Inject
    private CardApplicationRepository cardApplicationRepository;

    @Inject
    private AuditEventService auditEventService;

    @Override
    public CardApplication activate(UUID applicationId) {
        CardApplication app = cardApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new IllegalArgumentException("Application not found: " + applicationId));

        ApplicationStatus s = app.getStatus();
        if (s != ApplicationStatus.CARD_ISSUED && s != ApplicationStatus.AUTH_USER_ADDED
                && s != ApplicationStatus.AUTH_USER_SKIPPED
                && s != ApplicationStatus.BALANCE_TRANSFER_INITIATED) {
            throw new IllegalStateException("Card cannot be activated in status: " + s);
        }
        if (!"PENDING".equals(app.getActivationStatus())) {
            throw new IllegalStateException("Card activation status is not PENDING: " + app.getActivationStatus());
        }

        app.setActivationStatus("ACTIVE");
        app.setActivatedAt(LocalDateTime.now());
        CardApplication saved = cardApplicationRepository.saveAndFlush(app);

        auditEventService.log(saved.getId(), "ACTIVATION",
                s.name(), s.name(), "CARDHOLDER", "Card activated by cardholder", null);

        return saved;
    }
}
