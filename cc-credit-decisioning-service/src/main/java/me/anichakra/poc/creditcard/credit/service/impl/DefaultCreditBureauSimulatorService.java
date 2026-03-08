package me.anichakra.poc.creditcard.credit.service.impl;

import me.anichakra.poc.creditcard.credit.service.CreditBureauSimulatorService;
import org.springframework.stereotype.Service;

@Service
public class DefaultCreditBureauSimulatorService implements CreditBureauSimulatorService {

    @Override
    public int getCreditScore(String ssn) {
        if ("000-00-0000".equals(ssn)) return 580;
        if ("123-45-6789".equals(ssn)) return 750;
        if ("111-11-1111".equals(ssn)) return 480;   // very low - denial
        if ("222-22-2222".equals(ssn)) return 650;   // mid range
        if ("333-33-3333".equals(ssn)) return 720;   // good
        if ("444-44-4444".equals(ssn)) return 800;   // excellent
        if ("555-55-5555".equals(ssn)) return 610;   // borderline
        if ("666-66-6666".equals(ssn)) return 760;   // very good

        // Deterministic fallback based on SSN hash: 600-899
        int hash = Math.abs(ssn.hashCode());
        return 600 + (hash % 300);
    }
}
