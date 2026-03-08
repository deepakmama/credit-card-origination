package me.anichakra.poc.creditcard.kyc.repo;

import me.anichakra.poc.creditcard.kyc.domain.KycResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface KycResultRepository extends JpaRepository<KycResult, UUID> {
    Optional<KycResult> findByApplicationId(UUID applicationId);
}
