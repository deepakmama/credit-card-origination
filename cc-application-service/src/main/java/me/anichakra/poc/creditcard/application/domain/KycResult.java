package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Local DTO matching cc-kyc-service KycResult response.
 */
@Data
public class KycResult {
    private UUID id;
    private UUID applicationId;
    private Boolean identityVerified;
    private Boolean watchlistMatch;
    private String riskLevel;
    private String riskReason;
    private LocalDateTime verifiedAt;
}
