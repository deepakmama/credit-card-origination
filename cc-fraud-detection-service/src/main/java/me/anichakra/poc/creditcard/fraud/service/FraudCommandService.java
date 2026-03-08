package me.anichakra.poc.creditcard.fraud.service;

import me.anichakra.poc.creditcard.fraud.domain.CardApplicationInput;
import me.anichakra.poc.creditcard.fraud.domain.FraudResult;

public interface FraudCommandService {
    FraudResult evaluate(CardApplicationInput input);
}
