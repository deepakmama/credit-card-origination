package me.anichakra.poc.creditcard.fraud.repo;

import me.anichakra.poc.creditcard.fraud.domain.FraudResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface FraudResultRepository extends JpaRepository<FraudResult, UUID> {
    Optional<FraudResult> findByApplicationId(UUID applicationId);
}
