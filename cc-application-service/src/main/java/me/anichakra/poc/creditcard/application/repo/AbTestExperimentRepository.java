package me.anichakra.poc.creditcard.application.repo;

import me.anichakra.poc.creditcard.application.domain.AbTestExperiment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AbTestExperimentRepository extends JpaRepository<AbTestExperiment, UUID> {
    List<AbTestExperiment> findByStatus(String status);
}
