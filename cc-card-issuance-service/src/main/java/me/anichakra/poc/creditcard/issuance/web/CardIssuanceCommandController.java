package me.anichakra.poc.creditcard.issuance.web;

import me.anichakra.poc.creditcard.issuance.domain.CardApplicationInput;
import me.anichakra.poc.creditcard.issuance.domain.IssuedCard;
import me.anichakra.poc.creditcard.issuance.service.CardIssuanceCommandService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;

@RestController
@RequestMapping("/issued-card")
public class CardIssuanceCommandController {

    @Inject
    private CardIssuanceCommandService cardIssuanceCommandService;

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public IssuedCard issue(@RequestBody CardApplicationInput input) {
        return cardIssuanceCommandService.issue(input);
    }
}
