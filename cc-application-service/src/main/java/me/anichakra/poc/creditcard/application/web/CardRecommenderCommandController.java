package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.CardRecommendationRequest;
import me.anichakra.poc.creditcard.application.domain.CardRecommendationResult;
import me.anichakra.poc.creditcard.application.service.CardRecommenderService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;

@RestController
@RequestMapping("/card-recommendation")
public class CardRecommenderCommandController {

    @Inject
    private CardRecommenderService cardRecommenderService;

    @PostMapping
    @ResponseBody
    public CardRecommendationResult recommend(@RequestBody CardRecommendationRequest request) {
        return cardRecommenderService.recommend(request);
    }
}
