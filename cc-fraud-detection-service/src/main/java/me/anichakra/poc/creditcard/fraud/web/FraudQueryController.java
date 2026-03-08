package me.anichakra.poc.creditcard.fraud.web;

import me.anichakra.poc.creditcard.fraud.domain.FraudResult;
import me.anichakra.poc.creditcard.fraud.service.FraudQueryService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.UUID;

@RestController
@RequestMapping("/fraud-result")
public class FraudQueryController {

    @Inject
    private FraudQueryService fraudQueryService;

    @GetMapping("/{id}")
    @ResponseBody
    public FraudResult getById(@PathVariable UUID id) {
        return fraudQueryService.getById(id);
    }

    @GetMapping("/application/{applicationId}")
    @ResponseBody
    public FraudResult getByApplicationId(@PathVariable UUID applicationId) {
        return fraudQueryService.getByApplicationId(applicationId);
    }
}
