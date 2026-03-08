package me.anichakra.poc.creditcard.balancetransfer.domain;

import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "balance_transfer_record")
@Data
public class BalanceTransferRecord {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private UUID applicationId;

    private BigDecimal transferAmount;
    private String sourceBank;
    private String referenceNumber;
    private String status;
    private Integer estimatedCompletionDays;
    private LocalDateTime initiatedAt;

    @PrePersist
    public void prePersist() {
        initiatedAt = LocalDateTime.now();
    }
}
