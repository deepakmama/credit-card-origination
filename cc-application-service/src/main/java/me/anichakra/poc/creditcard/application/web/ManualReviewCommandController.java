package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.domain.ManualReviewApproveRequest;
import me.anichakra.poc.creditcard.application.domain.ManualReviewDenyRequest;
import me.anichakra.poc.creditcard.application.service.ManualReviewService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
@Tag(name = "Manual Review Commands", description = "Approve or deny applications in manual review status")
public class ManualReviewCommandController {

    @Inject
    private ManualReviewService manualReviewService;

    @PostMapping("/{id}/approve")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    @Operation(summary = "Approve a manual review application", description = "Approves an application in MANUAL_REVIEW status with an underwriter-specified credit limit and APR.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Application approved and pipeline continues to card issuance"),
            @ApiResponse(responseCode = "400", description = "Application not found or not in MANUAL_REVIEW status")
    })
    public CardApplication approve(@PathVariable UUID id,
                                   @RequestBody ManualReviewApproveRequest request) {
        return manualReviewService.approve(id, request);
    }

    @PostMapping("/{id}/deny")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    @Operation(summary = "Deny a manual review application", description = "Denies an application in MANUAL_REVIEW status with a denial reason.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Application denied"),
            @ApiResponse(responseCode = "400", description = "Application not found or not in MANUAL_REVIEW status")
    })
    public CardApplication deny(@PathVariable UUID id,
                                @RequestBody ManualReviewDenyRequest request) {
        return manualReviewService.deny(id, request);
    }
}
