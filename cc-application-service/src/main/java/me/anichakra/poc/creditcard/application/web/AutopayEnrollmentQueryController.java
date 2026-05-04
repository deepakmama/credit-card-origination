package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.AutopayEnrollment;
import me.anichakra.poc.creditcard.application.service.AutopayEnrollmentService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
@Tag(name = "Autopay Queries", description = "Retrieve autopay enrollment details for credit card accounts")
public class AutopayEnrollmentQueryController {

    @Inject
    private AutopayEnrollmentService autopayEnrollmentService;

    @GetMapping("/{id}/autopay")
    @ResponseBody
    @Operation(summary = "Get autopay enrollments", description = "Retrieves autopay enrollment records for a credit card application.")
    @ApiResponse(responseCode = "200", description = "List of autopay enrollments for the application")
    public List<AutopayEnrollment> getAutopay(@PathVariable UUID id) {
        return autopayEnrollmentService.getByApplicationId(id);
    }
}
