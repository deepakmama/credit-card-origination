package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.AutopayEnrollment;
import me.anichakra.poc.creditcard.application.domain.AutopayEnrollmentRequest;
import me.anichakra.poc.creditcard.application.service.AutopayEnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
@Tag(name = "Autopay Commands", description = "Enroll in and cancel autopay for credit card accounts")
public class AutopayEnrollmentCommandController {

    @Inject
    private AutopayEnrollmentService autopayEnrollmentService;

    @PostMapping("/{id}/autopay")
    @ResponseStatus(HttpStatus.CREATED)
    @ResponseBody
    @Operation(summary = "Enroll in autopay", description = "Enrolls a credit card account in automatic payment with specified payment type (minimum, statement balance, or fixed amount).")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Autopay enrollment created"),
            @ApiResponse(responseCode = "400", description = "Application not found or invalid enrollment data")
    })
    public AutopayEnrollment enroll(@PathVariable UUID id, @RequestBody AutopayEnrollmentRequest request) {
        return autopayEnrollmentService.enroll(id, request);
    }

    @PostMapping("/{id}/autopay/cancel")
    @ResponseBody
    @Operation(summary = "Cancel autopay", description = "Cancels the active autopay enrollment for a credit card account.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Autopay cancelled"),
            @ApiResponse(responseCode = "400", description = "Application not found or no active autopay enrollment")
    })
    public AutopayEnrollment cancel(@PathVariable UUID id) {
        return autopayEnrollmentService.cancel(id);
    }
}
