package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "spend_control")
@Data
public class SpendControl {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private UUID applicationId;

    // Categories: DINING, TRAVEL, SHOPPING, FUEL, GROCERIES, ENTERTAINMENT, TOTAL
    @Column(nullable = false)
    private String category;

    private BigDecimal monthlyLimit;

    private BigDecimal alertThreshold;

    private Boolean alertEnabled;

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
