package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "autopay_enrollment")
@Data
public class AutopayEnrollment {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private UUID applicationId;

    // MINIMUM / FULL_BALANCE / FIXED_AMOUNT
    @Column(nullable = false)
    private String paymentType;

    private BigDecimal fixedAmount;

    // 1-28
    @Column(nullable = false)
    private Integer paymentDueDay;

    // ACTIVE / CANCELLED
    private String status;

    private LocalDateTime enrolledAt;
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        if (enrolledAt == null) {
            enrolledAt = LocalDateTime.now();
        }
    }
}
