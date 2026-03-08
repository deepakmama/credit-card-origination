package me.anichakra.poc.creditcard.application.service;

import me.anichakra.poc.creditcard.application.domain.ProvePrefillRequest;
import me.anichakra.poc.creditcard.application.domain.ProvePrefillResult;

public interface PrefillService {
    ProvePrefillResult prefill(ProvePrefillRequest request);
}
