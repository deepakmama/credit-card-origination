package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.SystemConfiguration;
import me.anichakra.poc.creditcard.application.service.SystemConfigurationService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;

@RestController
@RequestMapping("/system-config")
@Tag(name = "System Configuration Queries", description = "Retrieve system configuration parameters")
public class SystemConfigurationQueryController {

    @Inject
    private SystemConfigurationService systemConfigurationService;

    @GetMapping
    @ResponseBody
    @Operation(summary = "Get all configurations", description = "Retrieves all system configurations, optionally filtered by category (e.g., CREDIT_DECISION, FRAUD_DETECTION, PIPELINE).")
    @ApiResponse(responseCode = "200", description = "List of system configurations")
    public List<SystemConfiguration> getAll(
            @Parameter(description = "Filter by category (e.g., CREDIT_DECISION, FRAUD_DETECTION, PIPELINE, OFFERS)")
            @RequestParam(required = false) String category) {
        if (category != null && !category.isBlank()) {
            return systemConfigurationService.getByCategory(category);
        }
        return systemConfigurationService.getAll();
    }

    @GetMapping("/{key}")
    @ResponseBody
    @Operation(summary = "Get configuration by key", description = "Retrieves a single system configuration entry by its unique key.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Configuration found"),
            @ApiResponse(responseCode = "400", description = "Configuration key not found")
    })
    public SystemConfiguration getByKey(@PathVariable String key) {
        return systemConfigurationService.getByKey(key);
    }
}
