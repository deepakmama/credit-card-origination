package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Pre-Approved Offer Commands", description = "Create, accept, and cancel pre-approved credit card offers")
public class PreapprovedOfferCommandController {

    @Inject
    private PreapprovedOfferService preapprovedOfferService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @ResponseBody
    @Operation(summary = "Create a pre-approved offer", description = "Creates a new pre-approved credit card offer for a prospective applicant.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Pre-approved offer created"),
            @ApiResponse(responseCode = "400", description = "Invalid offer data")
    })
    public PreapprovedOffer createOffer(@RequestBody PreapprovedOfferRequest request) {
        return preapprovedOfferService.create(request);
    }

    @PostMapping("/batch")
    @ResponseStatus(HttpStatus.CREATED)
    @ResponseBody
    @Operation(summary = "Create pre-approved offers in batch", description = "Creates multiple pre-approved credit card offers in a single request.")
    @ApiResponse(responseCode = "201", description = "Batch of pre-approved offers created")
    public List<PreapprovedOffer> createBatch(@RequestBody List<PreapprovedOfferRequest> requests) {
        return preapprovedOfferService.createBatch(requests);
    }

    @PostMapping("/{id}/accept")
    @ResponseBody
    @Operation(summary = "Accept a pre-approved offer", description = "Accepts a pre-approved offer and creates a new credit card application from it.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Offer accepted and application created"),
            @ApiResponse(responseCode = "400", description = "Offer not found or already accepted/cancelled")
    })
    public CardApplication acceptOffer(@PathVariable UUID id) {
        return preapprovedOfferService.accept(id);
    }

    @PostMapping("/{id}/cancel")
    @ResponseBody
    @Operation(summary = "Cancel a pre-approved offer", description = "Cancels a pre-approved offer so it can no longer be accepted.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Offer cancelled"),
            @ApiResponse(responseCode = "400", description = "Offer not found")
    })
    public PreapprovedOffer cancelOffer(@PathVariable UUID id) {
        return preapprovedOfferService.cancel(id);
    }
}
