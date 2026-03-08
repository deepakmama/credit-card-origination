package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.ProvePrefillRequest;
import me.anichakra.poc.creditcard.application.domain.ProvePrefillResult;
import me.anichakra.poc.creditcard.application.service.PrefillService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;

@RestController
@RequestMapping("/card-application")
public class PrefillCommandController {

    @Inject
    private PrefillService prefillService;

    @PostMapping("/prefill")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public ProvePrefillResult prefill(@RequestBody ProvePrefillRequest request) {
        return prefillService.prefill(request);
    }
}
