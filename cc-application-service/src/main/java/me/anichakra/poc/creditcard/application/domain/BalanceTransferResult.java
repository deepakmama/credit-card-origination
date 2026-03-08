package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class BalanceTransferResult {
    private UUID id;
    private UUID applicationId;
    private BigDecimal transferAmount;
    private String sourceBank;
    private String referenceNumber;
    private String status;
    private Integer estimatedCompletionDays;
    private LocalDateTime initiatedAt;
}
