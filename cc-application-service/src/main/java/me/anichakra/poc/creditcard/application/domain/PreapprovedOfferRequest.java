package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class PreapprovedOfferRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String ssn;
    private LocalDate dob;
    private String address;
    private String employerName;
    private String employmentType;
    private BigDecimal annualIncome;
    private Boolean existingBankRelationship;
    private String offeredCardType;
    private BigDecimal offeredCreditLimit;
    private BigDecimal offeredApr;
    private String targetSegment;
    private String targetBranch;
    private String targetLocation;
    private Integer expiryDays = 30;
}
