package me.anichakra.poc.creditcard.credit.service;

import me.anichakra.poc.creditcard.credit.domain.CardApplicationInput;
import me.anichakra.poc.creditcard.credit.domain.CreditDecision;

public interface CreditDecisionCommandService {
    CreditDecision decide(CardApplicationInput input);
}
