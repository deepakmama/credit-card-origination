package me.anichakra.poc.creditcard.income.service;

import me.anichakra.poc.creditcard.income.domain.CardApplicationInput;
import me.anichakra.poc.creditcard.income.domain.IncomeVerificationResult;

public interface IncomeVerificationCommandService {
    IncomeVerificationResult verify(CardApplicationInput input);
}
