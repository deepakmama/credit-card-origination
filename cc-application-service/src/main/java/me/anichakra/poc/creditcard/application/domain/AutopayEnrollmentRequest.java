package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class AutopayEnrollmentRequest {
    // MINIMUM / FULL_BALANCE / FIXED_AMOUNT
    private String paymentType;
    private BigDecimal fixedAmount;
    // 1-28
    private Integer paymentDueDay;
}
