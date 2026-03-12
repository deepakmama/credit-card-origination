package me.anichakra.poc.creditcard.application.service;

import me.anichakra.poc.creditcard.application.domain.CardRecommendationRequest;
import me.anichakra.poc.creditcard.application.domain.CardRecommendationResult;

public interface CardRecommenderService {
    CardRecommendationResult recommend(CardRecommendationRequest request);
}
