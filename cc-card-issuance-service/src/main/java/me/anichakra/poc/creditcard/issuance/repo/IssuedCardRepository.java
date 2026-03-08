package me.anichakra.poc.creditcard.issuance.repo;

import me.anichakra.poc.creditcard.issuance.domain.IssuedCard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface IssuedCardRepository extends JpaRepository<IssuedCard, UUID> {
    Optional<IssuedCard> findByApplicationId(UUID applicationId);
}
