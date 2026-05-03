package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

@Data
public class ConfigChangeSubmitRequest {
    private String proposedValue;
    private String requestedBy;
    private String justification;   // optional reason for the change
}
