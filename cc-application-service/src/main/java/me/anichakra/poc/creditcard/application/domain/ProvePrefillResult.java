package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

@Data
public class ProvePrefillResult {
    private String phone;
    private String firstName;
    private String lastName;
    private String dob;
    private String address;
    private String ssn;
    private String email;
    private String verificationStatus;  // VERIFIED | NOT_FOUND
}
