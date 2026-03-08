package me.anichakra.poc.creditcard.credit.web;

import me.anichakra.poc.creditcard.credit.domain.CardApplicationInput;
import me.anichakra.poc.creditcard.credit.domain.CreditDecision;
import me.anichakra.poc.creditcard.credit.service.CreditDecisionCommandService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;

@RestController
@RequestMapping("/credit-decision")
public class CreditDecisionCommandController {

    @Inject
    private CreditDecisionCommandService creditDecisionCommandService;

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public CreditDecision decide(@RequestBody CardApplicationInput input) {
        return creditDecisionCommandService.decide(input);
    }
}
