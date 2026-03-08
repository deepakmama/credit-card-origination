package me.anichakra.poc.creditcard.kyc.web;

import me.anichakra.poc.creditcard.kyc.domain.KycResult;
import me.anichakra.poc.creditcard.kyc.service.KycQueryService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.UUID;

@RestController
@RequestMapping("/kyc")
public class KycQueryController {

    @Inject
    private KycQueryService kycQueryService;

    @GetMapping("/{id}")
    @ResponseBody
    public KycResult getById(@PathVariable UUID id) {
        return kycQueryService.getById(id);
    }

    @GetMapping("/application/{applicationId}")
    @ResponseBody
    public KycResult getByApplicationId(@PathVariable UUID applicationId) {
        return kycQueryService.getByApplicationId(applicationId);
    }
}
