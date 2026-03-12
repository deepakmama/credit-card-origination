package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.ReengagementCampaign;
import me.anichakra.poc.creditcard.application.service.ReengagementCampaignService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
public class ReengagementQueryController {

    @Inject
    private ReengagementCampaignService reengagementCampaignService;

    @GetMapping("/{id}/reengagement")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public List<ReengagementCampaign> getCampaigns(@PathVariable UUID id) {
        return reengagementCampaignService.getByApplicationId(id);
    }
}
