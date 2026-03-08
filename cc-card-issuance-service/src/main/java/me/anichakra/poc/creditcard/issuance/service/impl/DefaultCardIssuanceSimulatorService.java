package me.anichakra.poc.creditcard.issuance.service.impl;

import me.anichakra.poc.creditcard.issuance.service.CardIssuanceSimulatorService;
import org.springframework.stereotype.Service;

@Service
public class DefaultCardIssuanceSimulatorService implements CardIssuanceSimulatorService {

    @Override
    public String generateMaskedCardNumber(String applicationId) {
        // Generate deterministic last 4 digits from applicationId hash
        int hash = Math.abs(applicationId.hashCode());
        int last4 = hash % 10000;
        return String.format("XXXX-XXXX-XXXX-%04d", last4);
    }

    @Override
    public String getCardNetwork(String cardType) {
        switch (cardType) {
            case "BALANCE_TRANSFER":
                return "MASTERCARD";
            case "CASH_BACK":
            case "NEW_TO_CREDIT":
            default:
                return "VISA";
        }
    }

    @Override
    public int getBillingCycleDay(String applicationId) {
        int hash = Math.abs(applicationId.hashCode());
        return 1 + (hash % 28);  // 1–28
    }
}
