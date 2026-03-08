package me.anichakra.poc.creditcard.prove.web;

import me.anichakra.poc.creditcard.prove.domain.PhoneInput;
import me.anichakra.poc.creditcard.prove.domain.ProveVerification;
import me.anichakra.poc.creditcard.prove.service.ProveCommandService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;

@RestController
@RequestMapping("/prove-prefill")
public class ProveCommandController {

    @Inject
    private ProveCommandService proveCommandService;

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public ProveVerification prefill(@RequestBody PhoneInput input) {
        return proveCommandService.prefill(input);
    }
}
