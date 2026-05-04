package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.ReengagementCampaign;
import me.anichakra.poc.creditcard.application.service.ReengagementCampaignService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
@Tag(name = "Reengagement Queries", description = "Retrieve reengagement campaigns for credit card applications")
public class ReengagementQueryController {

    @Inject
    private ReengagementCampaignService reengagementCampaignService;

    @GetMapping("/{id}/reengagement")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    @Operation(summary = "Get reengagement campaigns", description = "Retrieves all reengagement campaigns associated with a credit card application.")
    @ApiResponse(responseCode = "200", description = "List of reengagement campaigns for the application")
    public List<ReengagementCampaign> getCampaigns(@PathVariable UUID id) {
        return reengagementCampaignService.getByApplicationId(id);
    }
}
