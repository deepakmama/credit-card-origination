package me.anichakra.poc.creditcard.credit.web;

import me.anichakra.poc.creditcard.credit.domain.CreditDecision;
import me.anichakra.poc.creditcard.credit.service.CreditDecisionQueryService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.UUID;

@RestController
@RequestMapping("/credit-decision")
public class CreditDecisionQueryController {

    @Inject
    private CreditDecisionQueryService creditDecisionQueryService;

    @GetMapping("/{id}")
    @ResponseBody
    public CreditDecision getById(@PathVariable UUID id) {
        return creditDecisionQueryService.getById(id);
    }

    @GetMapping("/application/{applicationId}")
    @ResponseBody
    public CreditDecision getByApplicationId(@PathVariable UUID applicationId) {
        return creditDecisionQueryService.getByApplicationId(applicationId);
    }
}
