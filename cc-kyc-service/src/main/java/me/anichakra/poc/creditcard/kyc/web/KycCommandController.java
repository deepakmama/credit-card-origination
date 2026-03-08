package me.anichakra.poc.creditcard.kyc.web;

import me.anichakra.poc.creditcard.kyc.domain.CardApplicationInput;
import me.anichakra.poc.creditcard.kyc.domain.KycResult;
import me.anichakra.poc.creditcard.kyc.service.KycCommandService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;

@RestController
@RequestMapping("/kyc")
public class KycCommandController {

    @Inject
    private KycCommandService kycCommandService;

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public KycResult verify(@RequestBody CardApplicationInput input) {
        return kycCommandService.verify(input);
    }
}
