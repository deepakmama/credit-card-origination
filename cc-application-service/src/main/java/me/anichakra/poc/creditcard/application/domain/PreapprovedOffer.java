package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "preapproved_offer")
@Data
public class PreapprovedOffer {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(unique = true, nullable = false)
    private String offerCode;

    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String ssn;
    private LocalDate dob;

    @Column(length = 500)
    private String address;

    private String employerName;
    private String employmentType;
    private BigDecimal annualIncome;
    private Boolean existingBankRelationship;

    private String offeredCardType;
    private BigDecimal offeredCreditLimit;
    private BigDecimal offeredApr;

    // PREMIUM / STANDARD / STARTER
    private String targetSegment;
    private String targetBranch;
    private String targetLocation;

    // ACTIVE / ACCEPTED / EXPIRED / CANCELLED
    private String status;

    private LocalDateTime expiresAt;
    private LocalDateTime acceptedAt;
    private UUID applicationId;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (offerCode == null) {
            offerCode = "OFFER-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        }
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
