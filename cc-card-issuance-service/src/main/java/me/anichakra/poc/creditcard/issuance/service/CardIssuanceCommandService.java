package me.anichakra.poc.creditcard.issuance.service;

import me.anichakra.poc.creditcard.issuance.domain.CardApplicationInput;
import me.anichakra.poc.creditcard.issuance.domain.IssuedCard;

public interface CardIssuanceCommandService {
    IssuedCard issue(CardApplicationInput input);
}
