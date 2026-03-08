package me.anichakra.poc.creditcard.authuser.service;

import me.anichakra.poc.creditcard.authuser.domain.AuthorizedUser;
import me.anichakra.poc.creditcard.authuser.domain.CardApplicationInput;

public interface AuthUserCommandService {
    AuthorizedUser addAuthUser(CardApplicationInput input);
}
