package me.anichakra.poc.creditcard.application.service.impl;

import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.domain.ReengagementCampaign;
import me.anichakra.poc.creditcard.application.repo.ReengagementCampaignRepository;
import me.anichakra.poc.creditcard.application.service.ReengagementCampaignService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;

import javax.inject.Inject;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@CommandService
public class DefaultReengagementCampaignService implements ReengagementCampaignService {

    @Inject
    private ReengagementCampaignRepository reengagementCampaignRepository;

    @Override
    public List<ReengagementCampaign> createForDeniedApplication(CardApplication app) {
        if (app.getApplicant() == null || app.getApplicant().getEmail() == null) {
            return new ArrayList<>();
        }

        String email = app.getApplicant().getEmail();
        String name = app.getApplicant().getFirstName() + " " + app.getApplicant().getLastName();
        String reason = app.getDecisionReason();

        List<ReengagementCampaign> campaigns = new ArrayList<>();
        for (int offset : new int[]{30, 60, 90}) {
            ReengagementCampaign campaign = new ReengagementCampaign();
            campaign.setApplicationId(app.getId());
            campaign.setApplicantEmail(email);
            campaign.setApplicantName(name);
            campaign.setDenialReason(reason);
            campaign.setDayOffset(offset);
            campaign.setScheduledAt(app.getSubmittedAt() != null
                    ? app.getSubmittedAt().plusDays(offset)
                    : java.time.LocalDateTime.now().plusDays(offset));
            campaign.setStatus("SCHEDULED");
            campaigns.add(reengagementCampaignRepository.save(campaign));
        }
        return campaigns;
    }

    @Override
    public List<ReengagementCampaign> getByApplicationId(UUID applicationId) {
        return reengagementCampaignRepository.findByApplicationIdOrderByScheduledAtAsc(applicationId);
    }

    @Override
    public ReengagementCampaign cancel(UUID campaignId) {
        ReengagementCampaign campaign = reengagementCampaignRepository.findById(campaignId)
                .orElseThrow(() -> new IllegalArgumentException("Campaign not found: " + campaignId));
        campaign.setStatus("CANCELLED");
        return reengagementCampaignRepository.saveAndFlush(campaign);
    }
}
