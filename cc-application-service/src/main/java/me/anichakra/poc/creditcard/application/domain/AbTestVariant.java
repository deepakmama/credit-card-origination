package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "ab_test_variant")
@Data
public class AbTestVariant {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private UUID experimentId;

    // CONTROL / VARIANT_A / VARIANT_B
    @Column(nullable = false)
    private String variantName;

    @Column(length = 500)
    private String description;

    // 0-100
    private Integer allocationPercent;

    private String cardTypeOverride;
    private BigDecimal creditLimitMultiplier;
    private BigDecimal aprDiscount;

    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }
}
