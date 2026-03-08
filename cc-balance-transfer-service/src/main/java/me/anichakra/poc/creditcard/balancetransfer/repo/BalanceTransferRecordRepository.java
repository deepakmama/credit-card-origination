package me.anichakra.poc.creditcard.balancetransfer.repo;

import me.anichakra.poc.creditcard.balancetransfer.domain.BalanceTransferRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface BalanceTransferRecordRepository extends JpaRepository<BalanceTransferRecord, UUID> {
    Optional<BalanceTransferRecord> findByApplicationId(UUID applicationId);
}
