package me.anichakra.poc.creditcard.fraud.service;

public interface FraudSimulatorService {
    int getFraudScore(String ssn, String email, String address);
    String getSignals(String ssn, String email, String address);
    String getRecommendation(int fraudScore);
}
