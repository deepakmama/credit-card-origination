package me.anichakra.poc.creditcard.application.repo;

import me.anichakra.poc.creditcard.application.domain.ReengagementCampaign;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ReengagementCampaignRepository extends JpaRepository<ReengagementCampaign, UUID> {
    List<ReengagementCampaign> findByApplicationIdOrderByScheduledAtAsc(UUID applicationId);
}
