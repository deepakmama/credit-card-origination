package me.anichakra.poc.creditcard.application.repo;

import me.anichakra.poc.creditcard.application.domain.PreapprovedOffer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PreapprovedOfferRepository extends JpaRepository<PreapprovedOffer, UUID> {
    List<PreapprovedOffer> findByStatus(String status);
    List<PreapprovedOffer> findByTargetSegmentAndStatus(String targetSegment, String status);
    Optional<PreapprovedOffer> findByOfferCode(String offerCode);
}
