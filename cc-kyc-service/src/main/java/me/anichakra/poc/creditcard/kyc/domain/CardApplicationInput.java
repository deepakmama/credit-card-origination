package me.anichakra.poc.creditcard.kyc.domain;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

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

    // Pipeline-accumulated data
    private Integer creditScore;
    private BigDecimal approvedCreditLimit;
    private BigDecimal apr;
}
