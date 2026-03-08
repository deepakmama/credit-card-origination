package me.anichakra.poc.creditcard.application.service.impl;

import me.anichakra.poc.creditcard.application.domain.ProvePrefillRequest;
import me.anichakra.poc.creditcard.application.domain.ProvePrefillResult;
import me.anichakra.poc.creditcard.application.service.PrefillService;
import me.anichakra.poc.pilot.framework.annotation.ApplicationService;
import me.anichakra.poc.pilot.framework.rest.api.PostConsumer;

import javax.inject.Inject;
import javax.inject.Named;

@ApplicationService
public class DefaultPrefillService implements PrefillService {

    @Inject
    @Named("cc-prove")
    private PostConsumer<ProvePrefillRequest, ProvePrefillResult> proveConsumer;

    @Override
    public ProvePrefillResult prefill(ProvePrefillRequest request) {
        return proveConsumer.consume(request);
    }
}
