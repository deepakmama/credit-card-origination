package me.anichakra.poc.creditcard.application.repo;

import me.anichakra.poc.creditcard.application.domain.AutopayEnrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AutopayEnrollmentRepository extends JpaRepository<AutopayEnrollment, UUID> {
    List<AutopayEnrollment> findByApplicationId(UUID applicationId);
    void deleteByApplicationId(UUID applicationId);
}
