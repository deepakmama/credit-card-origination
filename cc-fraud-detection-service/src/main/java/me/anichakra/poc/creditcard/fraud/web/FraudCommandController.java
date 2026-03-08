package me.anichakra.poc.creditcard.fraud.web;

import me.anichakra.poc.creditcard.fraud.domain.CardApplicationInput;
import me.anichakra.poc.creditcard.fraud.domain.FraudResult;
import me.anichakra.poc.creditcard.fraud.service.FraudCommandService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;

@RestController
@RequestMapping("/fraud-result")
public class FraudCommandController {

    @Inject
    private FraudCommandService fraudCommandService;

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public FraudResult evaluate(@RequestBody CardApplicationInput input) {
        return fraudCommandService.evaluate(input);
    }
}
