package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "ab_test_experiment")
@Data
public class AbTestExperiment {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(length = 1000)
    private String description;

    // Comma-separated card types
    private String targetCardTypes;

    private BigDecimal targetMinIncome;
    private BigDecimal targetMaxIncome;

    // Comma-separated employment types
    private String targetEmploymentTypes;

    private Boolean targetExistingBankOnly;

    // Comma-separated branches
    private String targetBranches;

    // Comma-separated locations
    private String targetLocations;

    // DRAFT / ACTIVE / PAUSED / COMPLETED
    private String status;

    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
