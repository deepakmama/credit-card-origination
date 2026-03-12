package me.anichakra.poc.creditcard.application.service.impl;

import me.anichakra.poc.creditcard.application.domain.ApplicationStatus;
import me.anichakra.poc.creditcard.application.domain.AutopayEnrollment;
import me.anichakra.poc.creditcard.application.domain.AutopayEnrollmentRequest;
import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.repo.AutopayEnrollmentRepository;
import me.anichakra.poc.creditcard.application.repo.CardApplicationRepository;
import me.anichakra.poc.creditcard.application.service.AutopayEnrollmentService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;

import javax.inject.Inject;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@CommandService
public class DefaultAutopayEnrollmentService implements AutopayEnrollmentService {

    @Inject
    private AutopayEnrollmentRepository autopayEnrollmentRepository;

    @Inject
    private CardApplicationRepository cardApplicationRepository;

    private boolean isPostIssuance(ApplicationStatus status) {
        return status == ApplicationStatus.CARD_ISSUED
                || status == ApplicationStatus.AUTH_USER_ADDED
                || status == ApplicationStatus.AUTH_USER_SKIPPED
                || status == ApplicationStatus.BALANCE_TRANSFER_INITIATED;
    }

    @Override
    public AutopayEnrollment enroll(UUID applicationId, AutopayEnrollmentRequest request) {
        CardApplication app = cardApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new IllegalArgumentException("Application not found: " + applicationId));

        if (!isPostIssuance(app.getStatus())) {
            throw new IllegalStateException("Autopay can only be set up for post-issuance applications. Current status: " + app.getStatus());
        }

        if ("FIXED_AMOUNT".equals(request.getPaymentType())) {
            if (request.getFixedAmount() == null || request.getFixedAmount().compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Fixed amount must be greater than 0 for FIXED_AMOUNT payment type");
            }
        }

        // Delete existing enrollment
        autopayEnrollmentRepository.deleteByApplicationId(applicationId);

        AutopayEnrollment enrollment = new AutopayEnrollment();
        enrollment.setApplicationId(applicationId);
        enrollment.setPaymentType(request.getPaymentType());
        enrollment.setFixedAmount(request.getFixedAmount());
        enrollment.setPaymentDueDay(request.getPaymentDueDay() != null ? request.getPaymentDueDay() : 1);
        enrollment.setStatus("ACTIVE");
        enrollment.setEnrolledAt(LocalDateTime.now());

        return autopayEnrollmentRepository.saveAndFlush(enrollment);
    }

    @Override
    public List<AutopayEnrollment> getByApplicationId(UUID applicationId) {
        return autopayEnrollmentRepository.findByApplicationId(applicationId);
    }

    @Override
    public AutopayEnrollment cancel(UUID applicationId) {
        List<AutopayEnrollment> enrollments = autopayEnrollmentRepository.findByApplicationId(applicationId);
        AutopayEnrollment active = enrollments.stream()
                .filter(e -> "ACTIVE".equals(e.getStatus()))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No active autopay enrollment found for application: " + applicationId));
        active.setStatus("CANCELLED");
        return autopayEnrollmentRepository.saveAndFlush(active);
    }
}
