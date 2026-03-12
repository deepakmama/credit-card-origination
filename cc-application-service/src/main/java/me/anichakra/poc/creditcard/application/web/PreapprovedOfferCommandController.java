package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.domain.PreapprovedOffer;
import me.anichakra.poc.creditcard.application.domain.PreapprovedOfferRequest;
import me.anichakra.poc.creditcard.application.service.PreapprovedOfferService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/preapproved-offer")
public class PreapprovedOfferCommandController {

    @Inject
    private PreapprovedOfferService preapprovedOfferService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @ResponseBody
    public PreapprovedOffer createOffer(@RequestBody PreapprovedOfferRequest request) {
        return preapprovedOfferService.create(request);
    }

    @PostMapping("/batch")
    @ResponseStatus(HttpStatus.CREATED)
    @ResponseBody
    public List<PreapprovedOffer> createBatch(@RequestBody List<PreapprovedOfferRequest> requests) {
        return preapprovedOfferService.createBatch(requests);
    }

    @PostMapping("/{id}/accept")
    @ResponseBody
    public CardApplication acceptOffer(@PathVariable UUID id) {
        return preapprovedOfferService.accept(id);
    }

    @PostMapping("/{id}/cancel")
    @ResponseBody
    public PreapprovedOffer cancelOffer(@PathVariable UUID id) {
        return preapprovedOfferService.cancel(id);
    }
}
