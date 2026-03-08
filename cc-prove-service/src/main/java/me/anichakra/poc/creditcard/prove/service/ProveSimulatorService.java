package me.anichakra.poc.creditcard.prove.service;

import me.anichakra.poc.creditcard.prove.domain.ProveVerification;

public interface ProveSimulatorService {
    ProveVerification lookupByPhoneAndSsn4(String phone, String ssn4);
}
