package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Local DTO matching cc-fraud-detection-service FraudResult response.
 */
@Data
public class FraudResult {
    private UUID id;
    private UUID applicationId;
    private Integer fraudScore;
    private String signals;
    private String recommendation;
    private LocalDateTime evaluatedAt;
}
