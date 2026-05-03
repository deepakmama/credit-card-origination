package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "application_document")
@Data
public class ApplicationDocument {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private UUID applicationId;

    private String documentType;

    private String fileName;

    private String contentType;

    @Lob
    private byte[] content;

    private LocalDateTime uploadedAt;

    @Column(columnDefinition = "TEXT")
    private String extractedText;

    private Double ocrConfidence;

    private String ocrStatus;

    @PrePersist
    public void prePersist() {
        uploadedAt = LocalDateTime.now();
    }
}
