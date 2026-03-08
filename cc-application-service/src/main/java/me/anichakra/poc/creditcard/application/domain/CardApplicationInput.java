package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Flattened DTO passed to all downstream services in the pipeline.
 */
@Data
public class CardApplicationInput {

    private UUID applicationId;

    // Applicant fields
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

    // Card request fields
    private String cardType;
    private BigDecimal requestedCreditLimit;
    private BigDecimal balanceTransferAmount;
    private String balanceTransferBank;

    // Auth user fields
    private String authUserFirstName;
    private String authUserLastName;
    private LocalDate authUserDob;
    private String authUserRelationship;
    private String authUserEmail;

    // Pipeline-accumulated: from KYC
    private String kycRiskLevel;

    // Pipeline-accumulated: from Fraud
    private Integer fraudScore;
    private String fraudRecommendation;

    // Pipeline-accumulated: from Credit Decision
    private Integer creditScore;
    private BigDecimal approvedCreditLimit;
    private BigDecimal apr;
}
