package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.SystemConfiguration;
import me.anichakra.poc.creditcard.application.domain.SystemConfigurationUpdateRequest;
import me.anichakra.poc.creditcard.application.service.SystemConfigurationService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;

@RestController
@RequestMapping("/system-config")
@Tag(name = "System Configuration Commands", description = "Update and reset system configuration parameters")
public class SystemConfigurationCommandController {

    @Inject
    private SystemConfigurationService systemConfigurationService;

    @PutMapping("/{key}")
    @ResponseBody
    @Operation(summary = "Update a configuration value", description = "Updates the value and description of a system configuration entry by key.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Configuration updated successfully"),
            @ApiResponse(responseCode = "400", description = "Configuration key not found")
    })
    public SystemConfiguration update(@PathVariable String key,
                                      @RequestBody SystemConfigurationUpdateRequest request) {
        return systemConfigurationService.update(key, request);
    }

    @PostMapping("/bulk")
    @ResponseBody
    @Operation(summary = "Bulk update configurations", description = "Updates multiple system configuration entries in a single request.")
    @ApiResponse(responseCode = "200", description = "All configurations updated successfully")
    public List<SystemConfiguration> bulkUpdate(@RequestBody SystemConfigurationUpdateRequest.BulkRequest request) {
        return systemConfigurationService.bulkUpdate(request);
    }

    @PostMapping("/{key}/reset")
    @ResponseBody
    @Operation(summary = "Reset a configuration to default", description = "Resets a system configuration entry to its default value.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Configuration reset to default"),
            @ApiResponse(responseCode = "400", description = "Configuration key not found")
    })
    public SystemConfiguration resetToDefault(@PathVariable String key) {
        return systemConfigurationService.resetToDefault(key);
    }
}
