package me.anichakra.poc.creditcard.application.service.impl;

import me.anichakra.poc.creditcard.application.domain.*;
import me.anichakra.poc.creditcard.application.repo.CardApplicationRepository;
import me.anichakra.poc.creditcard.application.service.PostIssuanceService;
import me.anichakra.poc.pilot.framework.annotation.ApplicationService;
import me.anichakra.poc.pilot.framework.rest.api.PostConsumer;

import javax.inject.Inject;
import javax.inject.Named;
import java.util.UUID;

@ApplicationService
public class DefaultPostIssuanceService implements PostIssuanceService {

    @Inject
    @Named("cc-auth-user")
    private PostConsumer<CardApplicationInput, AuthUserResult> authUserConsumer;

    @Inject
    @Named("cc-balance-transfer")
    private PostConsumer<CardApplicationInput, BalanceTransferResult> balanceTransferConsumer;

    @Inject
    private CardApplicationRepository cardApplicationRepository;

    @Override
    public CardApplication addAuthUser(UUID appId, AuthUserRequest request) {
        CardApplication app = findApp(appId);

        if (!ApplicationStatus.CARD_ISSUED.equals(app.getStatus())) {
            throw new RuntimeException("Auth user can only be added when status is CARD_ISSUED");
        }

        CardApplicationInput input = new CardApplicationInput();
        input.setApplicationId(appId);
        input.setAuthUserFirstName(request.getFirstName());
        input.setAuthUserLastName(request.getLastName());
        input.setAuthUserDob(request.getDob());
        input.setAuthUserRelationship(request.getRelationship());
        input.setAuthUserEmail(request.getEmail());

        AuthUserResult result = authUserConsumer.consume(input);

        if (result.getId() != null) app.setAuthUserId(result.getId().toString());
        app.setAuthUserFirstName(result.getFirstName());
        app.setAuthUserLastName(result.getLastName());
        app.setAuthUserRelationship(result.getRelationship());
        app.setStatus(ApplicationStatus.AUTH_USER_ADDED);

        return cardApplicationRepository.saveAndFlush(app);
    }

    @Override
    public CardApplication skipAuthUser(UUID appId) {
        CardApplication app = findApp(appId);

        if (!ApplicationStatus.CARD_ISSUED.equals(app.getStatus())) {
            throw new RuntimeException("Auth user skip can only be performed when status is CARD_ISSUED");
        }

        app.setStatus(ApplicationStatus.AUTH_USER_SKIPPED);
        return cardApplicationRepository.saveAndFlush(app);
    }

    @Override
    public CardApplication initiateBalanceTransfer(UUID appId) {
        CardApplication app = findApp(appId);

        if (!ApplicationStatus.AUTH_USER_ADDED.equals(app.getStatus())
                && !ApplicationStatus.AUTH_USER_SKIPPED.equals(app.getStatus())) {
            throw new RuntimeException("Balance transfer can only be initiated after auth user step");
        }

        if (app.getCardRequest() == null || !CardType.BALANCE_TRANSFER.equals(app.getCardRequest().getCardType())) {
            throw new RuntimeException("Balance transfer is only available for BALANCE_TRANSFER card type");
        }

        CardApplicationInput input = new CardApplicationInput();
        input.setApplicationId(appId);
        input.setBalanceTransferAmount(app.getCardRequest().getBalanceTransferAmount());
        input.setBalanceTransferBank(app.getCardRequest().getBalanceTransferBank());

        BalanceTransferResult result = balanceTransferConsumer.consume(input);

        if (result.getId() != null) app.setBalanceTransferId(result.getId().toString());
        app.setBalanceTransferReferenceNumber(result.getReferenceNumber());
        app.setBalanceTransferStatus(result.getStatus());
        app.setBalanceTransferEstimatedDays(result.getEstimatedCompletionDays());
        app.setStatus(ApplicationStatus.BALANCE_TRANSFER_INITIATED);

        return cardApplicationRepository.saveAndFlush(app);
    }

    private CardApplication findApp(UUID appId) {
        return cardApplicationRepository.findById(appId)
                .orElseThrow(() -> new RuntimeException("CardApplication not found: " + appId));
    }
}
