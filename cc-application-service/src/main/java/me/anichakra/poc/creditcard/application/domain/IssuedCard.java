package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Local DTO matching cc-card-issuance-service IssuedCard response.
 */
@Data
public class IssuedCard {
    private UUID id;
    private UUID applicationId;
    private String cardAccountNumber;
    private String virtualCardNumber;
    private BigDecimal creditLimit;
    private BigDecimal apr;
    private String cardType;
    private String cardNetwork;
    private Integer billingCycleDay;
    private String activationStatus;
    private LocalDateTime issuedAt;
}
