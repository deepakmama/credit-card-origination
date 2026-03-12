package me.anichakra.poc.creditcard.application.repo;

import me.anichakra.poc.creditcard.application.domain.AbTestAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AbTestAssignmentRepository extends JpaRepository<AbTestAssignment, UUID> {
    Optional<AbTestAssignment> findByApplicationId(UUID applicationId);
    List<AbTestAssignment> findByExperimentId(UUID experimentId);
}
