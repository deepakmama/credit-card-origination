package me.anichakra.poc.creditcard.prove.repo;

import me.anichakra.poc.creditcard.prove.domain.ProveVerification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ProveVerificationRepository extends JpaRepository<ProveVerification, UUID> {
    Optional<ProveVerification> findByPhone(String phone);
}
