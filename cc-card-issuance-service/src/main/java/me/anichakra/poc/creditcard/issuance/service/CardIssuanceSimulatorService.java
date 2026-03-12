package me.anichakra.poc.creditcard.issuance.service;

public interface CardIssuanceSimulatorService {
    String generateMaskedCardNumber(String applicationId);
    String generateVirtualCardNumber(String applicationId);
    String getCardNetwork(String cardType);
    int getBillingCycleDay(String applicationId);
}
