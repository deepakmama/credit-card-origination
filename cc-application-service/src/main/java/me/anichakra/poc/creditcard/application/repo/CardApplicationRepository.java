package me.anichakra.poc.creditcard.application.repo;

import me.anichakra.poc.creditcard.application.domain.ApplicationStatus;
import me.anichakra.poc.creditcard.application.domain.CardApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CardApplicationRepository extends JpaRepository<CardApplication, UUID> {
    List<CardApplication> findByStatus(ApplicationStatus status);
}
