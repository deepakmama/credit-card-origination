package me.anichakra.poc.creditcard.kyc.service.impl;

import me.anichakra.poc.creditcard.kyc.service.KycSimulatorService;
import org.springframework.stereotype.Service;

@Service
public class DefaultKycSimulatorService implements KycSimulatorService {

    private static final String IDENTITY_FAIL_SSN = "000-00-0000";
    private static final String WATCHLIST_SSN = "999-99-9999";

    @Override
    public boolean isIdentityVerified(String ssn) {
        return !IDENTITY_FAIL_SSN.equals(ssn);
    }

    @Override
    public boolean isWatchlistMatch(String ssn) {
        return WATCHLIST_SSN.equals(ssn);
    }

    @Override
    public String getRiskLevel(String ssn) {
        if (IDENTITY_FAIL_SSN.equals(ssn) || WATCHLIST_SSN.equals(ssn)) {
            return "HIGH";
        }
        // Simulate medium risk for certain SSN patterns
        int hashCode = Math.abs(ssn.hashCode());
        if (hashCode % 5 == 0) {
            return "MEDIUM";
        }
        return "LOW";
    }

    @Override
    public String getRiskReason(String ssn) {
        if (IDENTITY_FAIL_SSN.equals(ssn)) {
            return "Identity verification failed - SSN not found in bureau records";
        }
        if (WATCHLIST_SSN.equals(ssn)) {
            return "Applicant appears on OFAC/watchlist";
        }
        String level = getRiskLevel(ssn);
        if ("MEDIUM".equals(level)) {
            return "Partial address mismatch detected";
        }
        return "Identity verified successfully";
    }
}
