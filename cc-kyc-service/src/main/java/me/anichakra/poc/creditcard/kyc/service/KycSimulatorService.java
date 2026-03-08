package me.anichakra.poc.creditcard.kyc.service;

public interface KycSimulatorService {
    boolean isIdentityVerified(String ssn);
    boolean isWatchlistMatch(String ssn);
    String getRiskLevel(String ssn);
    String getRiskReason(String ssn);
}
