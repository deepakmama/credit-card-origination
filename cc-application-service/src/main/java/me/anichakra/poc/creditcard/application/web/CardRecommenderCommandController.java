package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.CardRecommendationRequest;
import me.anichakra.poc.creditcard.application.domain.CardRecommendationResult;
import me.anichakra.poc.creditcard.application.service.CardRecommenderService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;

@RestController
@RequestMapping("/card-recommendation")
@Tag(name = "Card Recommender", description = "AI-powered credit card product recommendations")
public class CardRecommenderCommandController {

    @Inject
    private CardRecommenderService cardRecommenderService;

    @PostMapping
    @ResponseBody
    @Operation(summary = "Get card recommendations", description = "Analyzes applicant profile and spending habits to recommend the best-fit credit card product (CASH_BACK, BALANCE_TRANSFER, or NEW_TO_CREDIT).")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Recommendations generated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid recommendation request")
    })
    public CardRecommendationResult recommend(@RequestBody CardRecommendationRequest request) {
        return cardRecommenderService.recommend(request);
    }
}
