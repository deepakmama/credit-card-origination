package me.anichakra.poc.creditcard.application.service;

import me.anichakra.poc.creditcard.application.domain.PrequalificationRequest;
import me.anichakra.poc.creditcard.application.domain.PrequalificationResult;

public interface PrequalificationService {
    PrequalificationResult evaluate(PrequalificationRequest request);
}
