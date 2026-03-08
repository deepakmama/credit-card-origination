package me.anichakra.poc.creditcard.balancetransfer.service;

public interface BalanceTransferSimulatorService {
    String generateReferenceNumber(String sourceBank);
    int getEstimatedCompletionDays();
}
