package me.anichakra.poc.creditcard.application.repo;

import me.anichakra.poc.creditcard.application.domain.AbTestVariant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AbTestVariantRepository extends JpaRepository<AbTestVariant, UUID> {
    List<AbTestVariant> findByExperimentId(UUID experimentId);
}
