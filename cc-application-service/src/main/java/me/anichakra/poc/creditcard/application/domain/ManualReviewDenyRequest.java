package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

@Data
public class ManualReviewDenyRequest {
    // INSUFFICIENT_INCOME / HIGH_RISK / FRAUD_RISK / OTHER
    private String reason;
    private String notes;
}
