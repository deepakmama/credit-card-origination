package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.PreapprovedOffer;
import me.anichakra.poc.creditcard.application.service.PreapprovedOfferService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/preapproved-offer")
@Tag(name = "Pre-Approved Offer Queries", description = "Retrieve pre-approved credit card offers")
public class PreapprovedOfferQueryController {

    @Inject
    private PreapprovedOfferService preapprovedOfferService;

    @GetMapping
    @ResponseBody
    @Operation(summary = "Get all pre-approved offers", description = "Retrieves all pre-approved credit card offers.")
    @ApiResponse(responseCode = "200", description = "List of all pre-approved offers")
    public List<PreapprovedOffer> getAllOffers() {
        return preapprovedOfferService.getAll();
    }

    @GetMapping("/{id}")
    @ResponseBody
    @Operation(summary = "Get a pre-approved offer by ID", description = "Retrieves a single pre-approved offer by its unique identifier.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Offer found"),
            @ApiResponse(responseCode = "400", description = "Offer not found")
    })
    public PreapprovedOffer getOffer(@PathVariable UUID id) {
        return preapprovedOfferService.getById(id);
    }
}
