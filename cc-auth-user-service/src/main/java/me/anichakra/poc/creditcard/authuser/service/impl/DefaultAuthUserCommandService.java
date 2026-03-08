package me.anichakra.poc.creditcard.authuser.service.impl;

import me.anichakra.poc.creditcard.authuser.domain.AuthorizedUser;
import me.anichakra.poc.creditcard.authuser.domain.CardApplicationInput;
import me.anichakra.poc.creditcard.authuser.repo.AuthorizedUserRepository;
import me.anichakra.poc.creditcard.authuser.service.AuthUserCommandService;
import me.anichakra.poc.creditcard.authuser.service.AuthUserSimulatorService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;

import javax.inject.Inject;

@CommandService
public class DefaultAuthUserCommandService implements AuthUserCommandService {

    @Inject
    private AuthUserSimulatorService authUserSimulatorService;

    @Inject
    private AuthorizedUserRepository authorizedUserRepository;

    @Override
    public AuthorizedUser addAuthUser(CardApplicationInput input) {
        boolean success = authUserSimulatorService.isEnrollmentSuccessful(
                input.getAuthUserFirstName(), input.getAuthUserLastName());

        if (!success) {
            throw new RuntimeException("Auth user enrollment failed for: "
                    + input.getAuthUserFirstName() + " " + input.getAuthUserLastName());
        }

        AuthorizedUser user = new AuthorizedUser();
        user.setApplicationId(input.getApplicationId());
        user.setFirstName(input.getAuthUserFirstName());
        user.setLastName(input.getAuthUserLastName());
        user.setDob(input.getAuthUserDob());
        user.setRelationship(input.getAuthUserRelationship());
        user.setEmail(input.getAuthUserEmail());

        return authorizedUserRepository.saveAndFlush(user);
    }
}
