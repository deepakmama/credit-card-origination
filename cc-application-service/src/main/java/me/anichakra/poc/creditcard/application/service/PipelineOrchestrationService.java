package me.anichakra.poc.creditcard.application.service;

import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.domain.ReprocessRequest;

import java.math.BigDecimal;
import java.util.UUID;

public interface PipelineOrchestrationService {
    CardApplication orchestrate(CardApplication cardApplication);
    CardApplication reprocess(UUID id, ReprocessRequest request);
    CardApplication submitPreapproved(UUID id, BigDecimal annualIncome, BigDecimal monthlyHousingPayment);
}
