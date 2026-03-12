package me.anichakra.poc.creditcard.application.service;

import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.domain.PreapprovedOffer;
import me.anichakra.poc.creditcard.application.domain.PreapprovedOfferRequest;

import java.util.List;
import java.util.UUID;

public interface PreapprovedOfferService {
    PreapprovedOffer create(PreapprovedOfferRequest request);
    List<PreapprovedOffer> createBatch(List<PreapprovedOfferRequest> requests);
    List<PreapprovedOffer> getAll();
    PreapprovedOffer getById(UUID id);
    CardApplication accept(UUID offerId);
    PreapprovedOffer cancel(UUID offerId);
}
