package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.ConfigChangeRequest;
import me.anichakra.poc.creditcard.application.service.ConfigChangeRequestService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;

@RestController
@RequestMapping("/config-change-request")
@Tag(name = "Config Change Request Queries", description = "Retrieve configuration change requests")
public class ConfigChangeRequestQueryController {

    @Inject
    private ConfigChangeRequestService configChangeRequestService;

    @GetMapping
    @ResponseBody
    @Operation(summary = "Get all change requests", description = "Retrieves all configuration change requests, optionally filtered by status (PENDING, APPROVED, REJECTED, PUBLISHED).")
    @ApiResponse(responseCode = "200", description = "List of change requests")
    public List<ConfigChangeRequest> getAll(
            @Parameter(description = "Filter by status: PENDING, APPROVED, REJECTED, or PUBLISHED")
            @RequestParam(required = false) String status) {
        if (status != null && !status.isBlank()) {
            return configChangeRequestService.getByStatus(status.toUpperCase());
        }
        return configChangeRequestService.getAll();
    }
}
