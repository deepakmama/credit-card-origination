package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.PrequalificationRequest;
import me.anichakra.poc.creditcard.application.domain.PrequalificationResult;
import me.anichakra.poc.creditcard.application.service.PrequalificationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;

@RestController
public class PrequalificationCommandController {

    @Inject
    private PrequalificationService prequalificationService;

    @PostMapping("/prequalification")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public PrequalificationResult prequalify(@RequestBody PrequalificationRequest request) {
        return prequalificationService.evaluate(request);
    }
}
