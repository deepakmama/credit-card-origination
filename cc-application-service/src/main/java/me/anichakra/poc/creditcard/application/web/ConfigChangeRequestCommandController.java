package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.ConfigChangeRequest;
import me.anichakra.poc.creditcard.application.domain.ConfigChangeRequestAction;
import me.anichakra.poc.creditcard.application.domain.ConfigChangeSubmitRequest;
import me.anichakra.poc.creditcard.application.service.ConfigChangeRequestService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/config-change-request")
@Tag(name = "Config Change Request Commands", description = "Submit, approve, reject, and publish configuration change requests")
public class ConfigChangeRequestCommandController {

    @Inject
    private ConfigChangeRequestService configChangeRequestService;

    @PostMapping("/{configKey}/submit")
    @ResponseStatus(HttpStatus.CREATED)
    @ResponseBody
    @Operation(summary = "Submit a change request", description = "Submits a new configuration change request for review and approval.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Change request submitted successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid config key or request")
    })
    public ConfigChangeRequest submit(@PathVariable String configKey,
                                      @RequestBody ConfigChangeSubmitRequest request) {
        return configChangeRequestService.submit(configKey, request);
    }

    @PostMapping("/{id}/approve")
    @ResponseBody
    @Operation(summary = "Approve a change request", description = "Approves a pending configuration change request.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Change request approved"),
            @ApiResponse(responseCode = "400", description = "Change request not found or not in pending status")
    })
    public ConfigChangeRequest approve(@PathVariable UUID id,
                                       @RequestBody ConfigChangeRequestAction action) {
        return configChangeRequestService.approve(id, action);
    }

    @PostMapping("/{id}/reject")
    @ResponseBody
    @Operation(summary = "Reject a change request", description = "Rejects a pending configuration change request with a reason.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Change request rejected"),
            @ApiResponse(responseCode = "400", description = "Change request not found or not in pending status")
    })
    public ConfigChangeRequest reject(@PathVariable UUID id,
                                      @RequestBody ConfigChangeRequestAction action) {
        return configChangeRequestService.reject(id, action);
    }

    @PostMapping("/{id}/publish")
    @ResponseBody
    @Operation(summary = "Publish an approved change request", description = "Publishes an approved change request, applying the configuration change to the system.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Change request published and configuration updated"),
            @ApiResponse(responseCode = "400", description = "Change request not found or not in approved status")
    })
    public ConfigChangeRequest publish(@PathVariable UUID id,
                                       @RequestParam(required = false) String publishedBy) {
        return configChangeRequestService.publish(id, publishedBy);
    }

    @PostMapping("/publish-all")
    @ResponseBody
    @Operation(summary = "Publish all approved change requests", description = "Publishes all approved change requests in a single batch operation.")
    @ApiResponse(responseCode = "200", description = "All approved change requests published")
    public List<ConfigChangeRequest> publishAll(@RequestParam(required = false) String publishedBy) {
        return configChangeRequestService.publishAll(publishedBy);
    }
}
