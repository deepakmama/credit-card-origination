package me.anichakra.poc.creditcard.application.repo;

import me.anichakra.poc.creditcard.application.domain.ConfigChangeRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ConfigChangeRequestRepository extends JpaRepository<ConfigChangeRequest, UUID> {
    List<ConfigChangeRequest> findByStatusOrderByRequestedAtDesc(String status);
    List<ConfigChangeRequest> findAllByOrderByRequestedAtDesc();
    Optional<ConfigChangeRequest> findByConfigKeyAndStatus(String configKey, String status);
    boolean existsByConfigKeyAndStatus(String configKey, String status);
    List<ConfigChangeRequest> findByCategory(String category);
}
