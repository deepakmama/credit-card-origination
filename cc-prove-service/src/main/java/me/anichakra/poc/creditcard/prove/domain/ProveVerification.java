package me.anichakra.poc.creditcard.prove.domain;

import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "prove_verification")
@Data
public class ProveVerification {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private String phone;

    private String firstName;
    private String lastName;
    private String dob;
    private String address;
    private String ssn;
    private String email;

    @Column(nullable = false)
    private String verificationStatus;  // VERIFIED | NOT_FOUND

    private LocalDateTime verifiedAt;

    @PrePersist
    public void prePersist() {
        verifiedAt = LocalDateTime.now();
    }
}
