package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.PrequalificationRequest;
import me.anichakra.poc.creditcard.application.domain.PrequalificationResult;
import me.anichakra.poc.creditcard.application.service.PrequalificationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;

@RestController
@Tag(name = "Prequalification", description = "Soft-pull prequalification for credit card eligibility")
public class PrequalificationCommandController {

    @Inject
    private PrequalificationService prequalificationService;

    @PostMapping("/prequalification")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    @Operation(summary = "Run prequalification check", description = "Performs a soft-pull prequalification evaluation to determine credit card eligibility without impacting credit score.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Prequalification result returned"),
            @ApiResponse(responseCode = "400", description = "Invalid prequalification request data")
    })
    public PrequalificationResult prequalify(@RequestBody PrequalificationRequest request) {
        return prequalificationService.evaluate(request);
    }
}
