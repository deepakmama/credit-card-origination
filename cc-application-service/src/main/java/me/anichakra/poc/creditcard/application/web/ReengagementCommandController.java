package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.ReengagementCampaign;
import me.anichakra.poc.creditcard.application.service.ReengagementCampaignService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.UUID;

@RestController
@RequestMapping("/reengagement")
public class ReengagementCommandController {

    @Inject
    private ReengagementCampaignService reengagementCampaignService;

    @PostMapping("/{campaignId}/cancel")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public ReengagementCampaign cancel(@PathVariable UUID campaignId) {
        return reengagementCampaignService.cancel(campaignId);
    }
}
