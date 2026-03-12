package me.anichakra.poc.creditcard.application.repo;

import me.anichakra.poc.creditcard.application.domain.SpendControl;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpendControlRepository extends JpaRepository<SpendControl, UUID> {
    List<SpendControl> findByApplicationId(UUID applicationId);
    void deleteByApplicationId(UUID applicationId);
}
