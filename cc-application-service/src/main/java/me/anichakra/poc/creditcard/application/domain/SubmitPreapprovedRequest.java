package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class SubmitPreapprovedRequest {
    private BigDecimal annualIncome;
    private BigDecimal monthlyHousingPayment;
}
