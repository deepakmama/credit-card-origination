package me.anichakra.poc.creditcard.credit.domain;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
public class CardApplicationInput {

    private UUID applicationId;

    private String firstName;
    private String lastName;
    private String ssn;
    private LocalDate dob;
    private String email;
    private String phone;
    private String address;
    private String employmentType;
    private String employerName;
    private BigDecimal annualIncome;
    private BigDecimal monthlyHousingPayment;
    private Boolean existingBankRelationship;

    private String cardType;                  // CASH_BACK / BALANCE_TRANSFER / NEW_TO_CREDIT
    private BigDecimal requestedCreditLimit;
    private BigDecimal balanceTransferAmount;
    private String balanceTransferBank;

    // From KYC
    private String kycRiskLevel;

    // From Fraud
    private Integer fraudScore;
    private String fraudRecommendation;
}
