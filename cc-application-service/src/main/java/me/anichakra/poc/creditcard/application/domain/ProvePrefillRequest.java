package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

@Data
public class ProvePrefillRequest {
    private String phone;
    private String ssn4;  // last 4 digits of SSN
}
