package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class AbTestResultSummary {
    private UUID experimentId;
    private String experimentName;
    private String status;
    private List<VariantResult> variants;

    @Data
    public static class VariantResult {
        private UUID variantId;
        private String variantName;
        private Integer allocationPercent;
        private long totalAssigned;
        private long cardIssued;
        private long denied;
        private long manualReview;
        private double conversionRate;
    }
}
