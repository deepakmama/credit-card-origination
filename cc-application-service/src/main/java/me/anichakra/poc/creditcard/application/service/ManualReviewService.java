package me.anichakra.poc.creditcard.application.service;

import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.domain.ManualReviewApproveRequest;
import me.anichakra.poc.creditcard.application.domain.ManualReviewDenyRequest;

import java.util.UUID;

public interface ManualReviewService {
    CardApplication approve(UUID applicationId, ManualReviewApproveRequest request);
    CardApplication deny(UUID applicationId, ManualReviewDenyRequest request);
}
