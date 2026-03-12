package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class PrequalificationRequest {
    private String firstName;
    private String lastName;
    private LocalDate dob;
    private String address;
    private BigDecimal annualIncome;
    private BigDecimal monthlyHousingPayment;
    private String cardType;  // CASH_BACK / BALANCE_TRANSFER / NEW_TO_CREDIT
}
