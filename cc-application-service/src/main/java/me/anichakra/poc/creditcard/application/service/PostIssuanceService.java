package me.anichakra.poc.creditcard.application.service;

import me.anichakra.poc.creditcard.application.domain.AuthUserRequest;
import me.anichakra.poc.creditcard.application.domain.CardApplication;

import java.util.UUID;

public interface PostIssuanceService {
    CardApplication addAuthUser(UUID appId, AuthUserRequest request);
    CardApplication skipAuthUser(UUID appId);
    CardApplication initiateBalanceTransfer(UUID appId);
}
