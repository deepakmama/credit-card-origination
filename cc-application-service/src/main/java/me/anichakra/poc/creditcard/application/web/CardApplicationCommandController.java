package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.domain.ReprocessRequest;
import me.anichakra.poc.creditcard.application.domain.SubmitPreapprovedRequest;
import me.anichakra.poc.creditcard.application.service.PipelineOrchestrationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import javax.validation.Valid;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
@Tag(name = "Card Application Commands", description = "Submit, reprocess, and manage credit card applications")
public class CardApplicationCommandController {

    @Inject
    private PipelineOrchestrationService pipelineOrchestrationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @ResponseBody
    @Operation(summary = "Submit a new credit card application", description = "Submits a new application and orchestrates the full pipeline: KYC, fraud check, credit decision, income verification, and card issuance.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Application submitted and pipeline orchestration completed"),
            @ApiResponse(responseCode = "400", description = "Invalid application data")
    })
    public CardApplication submitApplication(@Valid @RequestBody CardApplication cardApplication) {
        return pipelineOrchestrationService.orchestrate(cardApplication);
    }

    @PostMapping("/{id}/reprocess")
    @ResponseBody
    @Operation(summary = "Reprocess an existing application", description = "Re-runs the pipeline orchestration for an existing application, optionally with updated income data.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Application reprocessed successfully"),
            @ApiResponse(responseCode = "400", description = "Application not found or invalid reprocess request")
    })
    public CardApplication reprocess(@PathVariable UUID id, @RequestBody ReprocessRequest request) {
        return pipelineOrchestrationService.reprocess(id, request);
    }

    @PostMapping("/{id}/submit-preapproved")
    @ResponseBody
    @Operation(summary = "Submit a pre-approved application", description = "Submits an application using a pre-approved offer with the applicant's income details.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Pre-approved application submitted successfully"),
            @ApiResponse(responseCode = "400", description = "Application or pre-approved offer not found")
    })
    public CardApplication submitPreapproved(@PathVariable UUID id, @RequestBody SubmitPreapprovedRequest request) {
        return pipelineOrchestrationService.submitPreapproved(id, request.getAnnualIncome(), request.getMonthlyHousingPayment());
    }
}
