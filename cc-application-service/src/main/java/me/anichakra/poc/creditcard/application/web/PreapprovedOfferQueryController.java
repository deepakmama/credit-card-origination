package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.PreapprovedOffer;
import me.anichakra.poc.creditcard.application.service.PreapprovedOfferService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/preapproved-offer")
public class PreapprovedOfferQueryController {

    @Inject
    private PreapprovedOfferService preapprovedOfferService;

    @GetMapping
    @ResponseBody
    public List<PreapprovedOffer> getAllOffers() {
        return preapprovedOfferService.getAll();
    }

    @GetMapping("/{id}")
    @ResponseBody
    public PreapprovedOffer getOffer(@PathVariable UUID id) {
        return preapprovedOfferService.getById(id);
    }
}
