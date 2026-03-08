package me.anichakra.poc.creditcard.fraud.service.impl;

import me.anichakra.poc.creditcard.fraud.service.FraudSimulatorService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DefaultFraudSimulatorService implements FraudSimulatorService {

    // Known high-risk SSNs
    private static final String HIGH_FRAUD_SSN = "111-11-1111";
    private static final String MEDIUM_FRAUD_SSN = "222-22-2222";

    @Override
    public int getFraudScore(String ssn, String email, String address) {
        if (HIGH_FRAUD_SSN.equals(ssn)) {
            return 92;
        }
        if (MEDIUM_FRAUD_SSN.equals(ssn)) {
            return 55;
        }
        // Deterministic score based on SSN hash
        int hash = Math.abs(ssn.hashCode());
        return 5 + (hash % 40); // returns 5–44 for most applicants (APPROVE range)
    }

    @Override
    public String getSignals(String ssn, String email, String address) {
        List<String> signals = new ArrayList<>();
        int score = getFraudScore(ssn, email, address);
        if (score > 70) {
            signals.add("VELOCITY");
            signals.add("IDENTITY_MISMATCH");
        } else if (score > 30) {
            signals.add("ADDRESS_MISMATCH");
        }
        return signals.isEmpty() ? "NONE" : String.join(",", signals);
    }

    @Override
    public String getRecommendation(int fraudScore) {
        if (fraudScore <= 30) {
            return "APPROVE";
        } else if (fraudScore <= 70) {
            return "REVIEW";
        } else {
            return "DECLINE";
        }
    }
}
