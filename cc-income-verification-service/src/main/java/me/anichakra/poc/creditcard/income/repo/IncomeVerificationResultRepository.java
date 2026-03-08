package me.anichakra.poc.creditcard.income.repo;

import me.anichakra.poc.creditcard.income.domain.IncomeVerificationResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface IncomeVerificationResultRepository extends JpaRepository<IncomeVerificationResult, UUID> {
    Optional<IncomeVerificationResult> findByApplicationId(UUID applicationId);
}
