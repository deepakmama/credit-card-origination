package me.anichakra.poc.creditcard.application.service;

import me.anichakra.poc.creditcard.application.domain.AutopayEnrollment;
import me.anichakra.poc.creditcard.application.domain.AutopayEnrollmentRequest;

import java.util.List;
import java.util.UUID;

public interface AutopayEnrollmentService {
    AutopayEnrollment enroll(UUID applicationId, AutopayEnrollmentRequest request);
    List<AutopayEnrollment> getByApplicationId(UUID applicationId);
    AutopayEnrollment cancel(UUID applicationId);
}
