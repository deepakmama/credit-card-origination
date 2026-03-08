package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import javax.persistence.Embeddable;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;

@Embeddable
@Data
public class Applicant {

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotBlank
    private String ssn;

    private LocalDate dob;

    private String email;

    private String phone;

    private String address;

    @Enumerated(EnumType.STRING)
    private EmploymentType employmentType;

    private String employerName;

    @NotNull
    @Positive
    private BigDecimal annualIncome;

    private BigDecimal monthlyHousingPayment;

    private Boolean existingBankRelationship;
}
