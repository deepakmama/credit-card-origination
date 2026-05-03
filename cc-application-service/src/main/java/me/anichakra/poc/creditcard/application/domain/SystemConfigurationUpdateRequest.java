package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import java.util.List;

@Data
public class SystemConfigurationUpdateRequest {
    private String configValue;
    private String modifiedBy;

    // for bulk update
    @Data
    public static class BulkEntry {
        private String configKey;
        private String configValue;
    }

    @Data
    public static class BulkRequest {
        private List<BulkEntry> updates;
        private String modifiedBy;
    }
}
