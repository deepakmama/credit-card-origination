package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AuthUserRequest {
    private String firstName;
    private String lastName;
    private LocalDate dob;
    private String relationship;
    private String email;
}
