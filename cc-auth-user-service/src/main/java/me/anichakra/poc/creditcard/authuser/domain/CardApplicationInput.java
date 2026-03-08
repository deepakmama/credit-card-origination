package me.anichakra.poc.creditcard.authuser.domain;

import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class CardApplicationInput {

    private UUID applicationId;

    private String authUserFirstName;
    private String authUserLastName;
    private LocalDate authUserDob;
    private String authUserRelationship;
    private String authUserEmail;
}
