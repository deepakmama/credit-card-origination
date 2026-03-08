package me.anichakra.poc.creditcard.issuance.web;

import me.anichakra.poc.creditcard.issuance.domain.IssuedCard;
import me.anichakra.poc.creditcard.issuance.service.CardIssuanceQueryService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.UUID;

@RestController
@RequestMapping("/issued-card")
public class CardIssuanceQueryController {

    @Inject
    private CardIssuanceQueryService cardIssuanceQueryService;

    @GetMapping("/{id}")
    @ResponseBody
    public IssuedCard getById(@PathVariable UUID id) {
        return cardIssuanceQueryService.getById(id);
    }

    @GetMapping("/application/{applicationId}")
    @ResponseBody
    public IssuedCard getByApplicationId(@PathVariable UUID applicationId) {
        return cardIssuanceQueryService.getByApplicationId(applicationId);
    }
}
