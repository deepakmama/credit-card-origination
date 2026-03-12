package me.anichakra.poc.creditcard.application.domain;

public enum ApplicationStatus {
    PRE_APPROVED,
    SUBMITTED,
    KYC_REVIEW,
    FRAUD_SCREENING,
    CREDIT_REVIEW,
    INCOME_VERIFICATION,
    CARD_ISSUED,
    DENIED,
    MANUAL_REVIEW,
    AUTH_USER_ADDED,
    AUTH_USER_SKIPPED,
    BALANCE_TRANSFER_INITIATED
}
