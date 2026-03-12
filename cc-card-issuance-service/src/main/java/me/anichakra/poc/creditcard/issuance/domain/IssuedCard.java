package me.anichakra.poc.creditcard.issuance.domain;

import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "issued_card")
@Data
public class IssuedCard {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false, unique = true)
    private UUID applicationId;

    @Column(unique = true)
    private String cardAccountNumber;   // masked: XXXX-XXXX-XXXX-NNNN

    private String virtualCardNumber;   // virtual: XXXX-XXXX-XXXX-VVVV

    private BigDecimal creditLimit;

    private BigDecimal apr;

    private String cardType;            // CASH_BACK / BALANCE_TRANSFER / NEW_TO_CREDIT

    private String cardNetwork;         // VISA / MASTERCARD

    private Integer billingCycleDay;    // 1–28

    private String activationStatus;    // PENDING / ACTIVE

    private LocalDateTime issuedAt;

    @PrePersist
    public void prePersist() {
        issuedAt = LocalDateTime.now();
        if (activationStatus == null) {
            activationStatus = "PENDING";
        }
    }
}
