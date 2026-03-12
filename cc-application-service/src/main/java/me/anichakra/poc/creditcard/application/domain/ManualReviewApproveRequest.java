package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ManualReviewApproveRequest {
    private BigDecimal approvedCreditLimit;
    private BigDecimal apr;
    private String notes;
}
