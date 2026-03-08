package me.anichakra.poc.creditcard.prove.service;

import me.anichakra.poc.creditcard.prove.domain.PhoneInput;
import me.anichakra.poc.creditcard.prove.domain.ProveVerification;

public interface ProveCommandService {
    ProveVerification prefill(PhoneInput input);
}
