package me.anichakra.poc.creditcard.prove.service.impl;

import me.anichakra.poc.creditcard.prove.domain.PhoneInput;
import me.anichakra.poc.creditcard.prove.domain.ProveVerification;
import me.anichakra.poc.creditcard.prove.repo.ProveVerificationRepository;
import me.anichakra.poc.creditcard.prove.service.ProveCommandService;
import me.anichakra.poc.creditcard.prove.service.ProveSimulatorService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;

import javax.inject.Inject;

@CommandService
public class DefaultProveCommandService implements ProveCommandService {

    @Inject
    private ProveSimulatorService proveSimulatorService;

    @Inject
    private ProveVerificationRepository proveVerificationRepository;

    @Override
    public ProveVerification prefill(PhoneInput input) {
        String phone = input.getPhone();
        ProveVerification verification = proveSimulatorService.lookupByPhone(phone);
        return proveVerificationRepository.saveAndFlush(verification);
    }
}
