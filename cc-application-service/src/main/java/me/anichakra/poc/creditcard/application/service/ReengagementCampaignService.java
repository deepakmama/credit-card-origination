package me.anichakra.poc.creditcard.application.service;

import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.domain.ReengagementCampaign;

import java.util.List;
import java.util.UUID;

public interface ReengagementCampaignService {
    List<ReengagementCampaign> createForDeniedApplication(CardApplication app);
    List<ReengagementCampaign> getByApplicationId(UUID applicationId);
    ReengagementCampaign cancel(UUID campaignId);
}
