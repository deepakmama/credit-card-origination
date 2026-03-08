package me.anichakra.poc.creditcard.credit.repo;

import me.anichakra.poc.creditcard.credit.domain.CreditDecision;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CreditDecisionRepository extends JpaRepository<CreditDecision, UUID> {
    Optional<CreditDecision> findByApplicationId(UUID applicationId);
}
