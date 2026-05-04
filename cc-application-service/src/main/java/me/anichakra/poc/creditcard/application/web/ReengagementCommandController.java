package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.ReengagementCampaign;
import me.anichakra.poc.creditcard.application.service.ReengagementCampaignService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.UUID;

@RestController
@RequestMapping("/reengagement")
@Tag(name = "Reengagement Commands", description = "Manage reengagement campaigns for credit card applicants")
public class ReengagementCommandController {

    @Inject
    private ReengagementCampaignService reengagementCampaignService;

    @PostMapping("/{campaignId}/cancel")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    @Operation(summary = "Cancel a reengagement campaign", description = "Cancels an active reengagement campaign for a previously denied or abandoned applicant.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Campaign cancelled successfully"),
            @ApiResponse(responseCode = "400", description = "Campaign not found")
    })
    public ReengagementCampaign cancel(@PathVariable UUID campaignId) {
        return reengagementCampaignService.cancel(campaignId);
    }
}
