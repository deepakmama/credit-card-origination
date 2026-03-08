package me.anichakra.poc.creditcard.kyc.service;

import me.anichakra.poc.creditcard.kyc.domain.CardApplicationInput;
import me.anichakra.poc.creditcard.kyc.domain.KycResult;

public interface KycCommandService {
    KycResult verify(CardApplicationInput input);
}
