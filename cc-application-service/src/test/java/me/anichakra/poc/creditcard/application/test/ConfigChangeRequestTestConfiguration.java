package me.anichakra.poc.creditcard.application.test;

import me.anichakra.poc.creditcard.application.domain.*;
import me.anichakra.poc.pilot.framework.rest.api.PostConsumer;
import me.anichakra.poc.pilot.framework.test.annotation.MockConfiguration;
import me.anichakra.poc.pilot.framework.test.annotation.MockInjectable;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Mock configuration for all REST consumers required by the cc-application-service
 * Spring context. The ConfigChangeRequest tests do not exercise pipeline endpoints,
 * but the application context requires these beans to start.
 */
@MockConfiguration
public class ConfigChangeRequestTestConfiguration {

    @MockInjectable(name = "cc-kyc")
    public PostConsumer<CardApplicationInput, KycResult> kycConsumer() {
        @SuppressWarnings("unchecked")
        PostConsumer<CardApplicationInput, KycResult> consumer = mock(PostConsumer.class);
        KycResult result = new KycResult();
        result.setIdentityVerified(true);
        result.setRiskLevel("LOW");
        when(consumer.consume(any())).thenReturn(result);
        return consumer;
    }

    @MockInjectable(name = "cc-fraud")
    public PostConsumer<CardApplicationInput, FraudResult> fraudConsumer() {
        @SuppressWarnings("unchecked")
        PostConsumer<CardApplicationInput, FraudResult> consumer = mock(PostConsumer.class);
        FraudResult result = new FraudResult();
        result.setFraudScore(10);
        result.setRecommendation("PASS");
        when(consumer.consume(any())).thenReturn(result);
        return consumer;
    }

    @MockInjectable(name = "cc-credit-decision")
    public PostConsumer<CardApplicationInput, CreditDecision> creditConsumer() {
        @SuppressWarnings("unchecked")
        PostConsumer<CardApplicationInput, CreditDecision> consumer = mock(PostConsumer.class);
        CreditDecision decision = new CreditDecision();
        decision.setDecisionType("APPROVED");
        decision.setCreditScore(750);
        when(consumer.consume(any())).thenReturn(decision);
        return consumer;
    }

    @MockInjectable(name = "cc-income-verification")
    public PostConsumer<CardApplicationInput, IncomeVerificationResult> incomeConsumer() {
        @SuppressWarnings("unchecked")
        PostConsumer<CardApplicationInput, IncomeVerificationResult> consumer = mock(PostConsumer.class);
        IncomeVerificationResult result = new IncomeVerificationResult();
        result.setIncomeVerified(true);
        result.setRecommendation("APPROVE");
        when(consumer.consume(any())).thenReturn(result);
        return consumer;
    }

    @MockInjectable(name = "cc-card-issuance")
    public PostConsumer<CardApplicationInput, IssuedCard> issuanceConsumer() {
        @SuppressWarnings("unchecked")
        PostConsumer<CardApplicationInput, IssuedCard> consumer = mock(PostConsumer.class);
        IssuedCard card = new IssuedCard();
        card.setCardNetwork("VISA");
        card.setActivationStatus("PENDING");
        when(consumer.consume(any())).thenReturn(card);
        return consumer;
    }

    @MockInjectable(name = "cc-prove")
    public PostConsumer<ProvePrefillRequest, ProvePrefillResult> proveConsumer() {
        @SuppressWarnings("unchecked")
        PostConsumer<ProvePrefillRequest, ProvePrefillResult> consumer = mock(PostConsumer.class);
        ProvePrefillResult result = new ProvePrefillResult();
        when(consumer.consume(any())).thenReturn(result);
        return consumer;
    }

    @MockInjectable(name = "cc-auth-user")
    public PostConsumer<CardApplicationInput, AuthUserResult> authUserConsumer() {
        @SuppressWarnings("unchecked")
        PostConsumer<CardApplicationInput, AuthUserResult> consumer = mock(PostConsumer.class);
        AuthUserResult result = new AuthUserResult();
        when(consumer.consume(any())).thenReturn(result);
        return consumer;
    }

    @MockInjectable(name = "cc-balance-transfer")
    public PostConsumer<CardApplicationInput, BalanceTransferResult> balanceTransferConsumer() {
        @SuppressWarnings("unchecked")
        PostConsumer<CardApplicationInput, BalanceTransferResult> consumer = mock(PostConsumer.class);
        BalanceTransferResult result = new BalanceTransferResult();
        when(consumer.consume(any())).thenReturn(result);
        return consumer;
    }
}
