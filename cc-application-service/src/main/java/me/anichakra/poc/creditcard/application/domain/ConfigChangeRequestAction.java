package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

@Data
public class ConfigChangeRequestAction {
    private String actor;       // who is performing the action
    private String comments;    // required for REJECT, optional for APPROVE
}
