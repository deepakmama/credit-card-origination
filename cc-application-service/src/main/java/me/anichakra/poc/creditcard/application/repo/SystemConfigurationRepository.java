package me.anichakra.poc.creditcard.application.repo;

import me.anichakra.poc.creditcard.application.domain.SystemConfiguration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SystemConfigurationRepository extends JpaRepository<SystemConfiguration, UUID> {
    List<SystemConfiguration> findByCategory(String category);
    Optional<SystemConfiguration> findByConfigKey(String configKey);
    boolean existsByConfigKey(String configKey);
}
