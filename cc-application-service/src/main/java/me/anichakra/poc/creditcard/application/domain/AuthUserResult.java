package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class AuthUserResult {
    private UUID id;
    private UUID applicationId;
    private String firstName;
    private String lastName;
    private String relationship;
    private LocalDateTime addedAt;
}
