package me.anichakra.poc.creditcard.prove.domain;

import lombok.Data;

@Data
public class PhoneInput {
    private String phone;
    private String ssn4;  // last 4 digits of SSN
}
