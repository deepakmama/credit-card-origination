package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.ProvePrefillRequest;
import me.anichakra.poc.creditcard.application.domain.ProvePrefillResult;
import me.anichakra.poc.creditcard.application.service.PrefillService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;

@RestController
@RequestMapping("/card-application")
@Tag(name = "Prefill Commands", description = "Phone-based identity prefill via PROVE integration")
public class PrefillCommandController {

    @Inject
    private PrefillService prefillService;

    @PostMapping("/prefill")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    @Operation(summary = "Prefill applicant data using phone number", description = "Uses PROVE service to verify identity and prefill applicant information (name, address, DOB) from a phone number.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Prefill data retrieved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid phone number or PROVE lookup failed")
    })
    public ProvePrefillResult prefill(@RequestBody ProvePrefillRequest request) {
        return prefillService.prefill(request);
    }
}
