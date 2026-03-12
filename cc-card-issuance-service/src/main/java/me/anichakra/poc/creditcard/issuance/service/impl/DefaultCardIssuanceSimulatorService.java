package me.anichakra.poc.creditcard.issuance.service.impl;

import me.anichakra.poc.creditcard.issuance.service.CardIssuanceSimulatorService;
import org.springframework.stereotype.Service;

@Service
public class DefaultCardIssuanceSimulatorService implements CardIssuanceSimulatorService {

    @Override
    public String generateMaskedCardNumber(String applicationId) {
        int hash = Math.abs(applicationId.hashCode());
        int last4 = hash % 10000;
        return String.format("XXXX-XXXX-XXXX-%04d", last4);
    }

    @Override
    public String generateVirtualCardNumber(String applicationId) {
        // Use a different multiplier so the virtual number is distinct from the physical card number
        int hash = Math.abs(applicationId.hashCode() * 31 + 17);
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
