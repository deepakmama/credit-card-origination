package me.anichakra.poc.creditcard.application.service.impl;

import me.anichakra.poc.creditcard.application.domain.SystemConfiguration;
import me.anichakra.poc.creditcard.application.domain.SystemConfigurationUpdateRequest;
import me.anichakra.poc.creditcard.application.repo.SystemConfigurationRepository;
import me.anichakra.poc.creditcard.application.service.SystemConfigurationService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@CommandService
public class DefaultSystemConfigurationService implements SystemConfigurationService {

    @Inject
    private SystemConfigurationRepository systemConfigurationRepository;

    @PostConstruct
    public void seedDefaults() {
        List<Object[]> defaults = Arrays.asList(
            // category, key, value, dataType, description
            // ── CREDIT_DECISION ──────────────────────────────────────
            new Object[]{"CREDIT_DECISION", "credit.cashback.min_credit_score",     "650",   "NUMBER",  "Minimum credit score required for Cash Back card approval"},
            new Object[]{"CREDIT_DECISION", "credit.cashback.max_dti_percent",       "50",    "NUMBER",  "Maximum debt-to-income ratio (%) for Cash Back card"},
            new Object[]{"CREDIT_DECISION", "credit.cashback.base_credit_limit",     "10000", "NUMBER",  "Base credit limit ($) issued for approved Cash Back applications"},
            new Object[]{"CREDIT_DECISION", "credit.cashback.apr_percent",           "21.99", "NUMBER",  "Annual Percentage Rate (%) for Cash Back card"},
            new Object[]{"CREDIT_DECISION", "credit.balance_transfer.min_credit_score", "640", "NUMBER", "Minimum credit score required for Balance Transfer card approval"},
            new Object[]{"CREDIT_DECISION", "credit.balance_transfer.max_dti_percent",  "45",  "NUMBER", "Maximum debt-to-income ratio (%) for Balance Transfer card"},
            new Object[]{"CREDIT_DECISION", "credit.balance_transfer.base_credit_limit","5000","NUMBER", "Base credit limit ($) issued for approved Balance Transfer applications"},
            new Object[]{"CREDIT_DECISION", "credit.balance_transfer.apr_percent",      "18.99","NUMBER","Annual Percentage Rate (%) for Balance Transfer card"},
            new Object[]{"CREDIT_DECISION", "credit.new_to_credit.min_credit_score",  "580",  "NUMBER",  "Minimum credit score required for New to Credit card approval"},
            new Object[]{"CREDIT_DECISION", "credit.new_to_credit.max_dti_percent",   "43",   "NUMBER",  "Maximum debt-to-income ratio (%) for New to Credit card"},
            new Object[]{"CREDIT_DECISION", "credit.new_to_credit.base_credit_limit", "500",  "NUMBER",  "Base credit limit ($) issued for approved New to Credit applications"},
            new Object[]{"CREDIT_DECISION", "credit.new_to_credit.apr_percent",       "24.99","NUMBER",  "Annual Percentage Rate (%) for New to Credit card"},
            // ── FRAUD_DETECTION ──────────────────────────────────────
            new Object[]{"FRAUD_DETECTION", "fraud.auto_deny_score",        "80",   "NUMBER",  "Fraud score at or above this threshold triggers automatic denial"},
            new Object[]{"FRAUD_DETECTION", "fraud.manual_review_score",    "60",   "NUMBER",  "Fraud score at or above this threshold routes application to manual review"},
            new Object[]{"FRAUD_DETECTION", "fraud.high_risk_enabled",      "true", "BOOLEAN", "Enable high-risk fraud detection rules (velocity checks, device fingerprint)"},
            new Object[]{"FRAUD_DETECTION", "fraud.velocity_check_enabled", "true", "BOOLEAN", "Flag applications from same IP/device within 24 hours"},
            // ── PIPELINE ─────────────────────────────────────────────
            new Object[]{"PIPELINE", "pipeline.income_cashflow_min_score",      "40",   "NUMBER",  "Minimum cashflow score from income verification; below this routes to manual review"},
            new Object[]{"PIPELINE", "pipeline.kyc_verification_required",      "true", "BOOLEAN", "Require KYC verification step in the pipeline"},
            new Object[]{"PIPELINE", "pipeline.fraud_check_enabled",            "true", "BOOLEAN", "Enable fraud screening step in the pipeline"},
            new Object[]{"PIPELINE", "pipeline.income_verification_enabled",    "true", "BOOLEAN", "Enable income verification step in the pipeline"},
            new Object[]{"PIPELINE", "pipeline.max_reprocess_attempts",         "3",    "NUMBER",  "Maximum number of times an application can be reprocessed after manual review"},
            // ── OFFERS ───────────────────────────────────────────────
            new Object[]{"OFFERS", "offer.default_expiry_days",     "30",     "NUMBER",  "Default number of days before a pre-approved offer expires"},
            new Object[]{"OFFERS", "offer.max_batch_size",          "100",    "NUMBER",  "Maximum number of offers allowed in a single batch upload"},
            new Object[]{"OFFERS", "offer.premium_min_income",      "100000", "NUMBER",  "Minimum annual income ($) to qualify for PREMIUM segment offers"},
            new Object[]{"OFFERS", "offer.standard_min_income",     "50000",  "NUMBER",  "Minimum annual income ($) to qualify for STANDARD segment offers"},
            new Object[]{"OFFERS", "offer.auto_expire_enabled",     "true",   "BOOLEAN", "Automatically expire offers past their expiry date"},
            // ── AUTOPAY ──────────────────────────────────────────────
            new Object[]{"AUTOPAY", "autopay.min_payment_day",         "1",    "NUMBER",  "Earliest day of month allowed for autopay payment due date"},
            new Object[]{"AUTOPAY", "autopay.max_payment_day",         "28",   "NUMBER",  "Latest day of month allowed for autopay payment due date"},
            new Object[]{"AUTOPAY", "autopay.fixed_amount_minimum",    "25",   "NUMBER",  "Minimum fixed payment amount ($) for FIXED_AMOUNT autopay enrollment"},
            new Object[]{"AUTOPAY", "autopay.enrollment_required",     "false","BOOLEAN", "Require autopay enrollment as part of card activation flow"},
            // ── WELCOME_JOURNEY ──────────────────────────────────────
            new Object[]{"WELCOME_JOURNEY", "journey.total_steps",                  "5",    "NUMBER",  "Total number of steps in the post-issuance welcome journey"},
            new Object[]{"WELCOME_JOURNEY", "journey.paperless_step_enabled",       "true", "BOOLEAN", "Show paperless enrollment as a welcome journey step"},
            new Object[]{"WELCOME_JOURNEY", "journey.spending_limits_step_enabled", "true", "BOOLEAN", "Show spending limits setup as a welcome journey step"},
            new Object[]{"WELCOME_JOURNEY", "journey.auth_user_step_enabled",       "true", "BOOLEAN", "Show authorized user addition as a welcome journey step"},
            new Object[]{"WELCOME_JOURNEY", "journey.completion_banner_enabled",    "true", "BOOLEAN", "Show celebration banner when all journey steps are completed"},
            // ── CARD_RECOMMENDER ─────────────────────────────────────
            new Object[]{"CARD_RECOMMENDER", "recommender.balance_transfer_priority", "true",  "BOOLEAN", "Prioritize Balance Transfer card recommendation when applicant flags balance transfer need"},
            new Object[]{"CARD_RECOMMENDER", "recommender.income_low_threshold",      "30000", "NUMBER",  "Annual income ($) below which New to Credit card is recommended"},
            new Object[]{"CARD_RECOMMENDER", "recommender.income_mid_threshold",      "50000", "NUMBER",  "Annual income ($) above which Cash Back card (MEDIUM confidence) is recommended"},
            new Object[]{"CARD_RECOMMENDER", "recommender.income_high_threshold",     "70000", "NUMBER",  "Annual income ($) above which Cash Back card (HIGH confidence) is recommended (with bank relationship)"},
            new Object[]{"CARD_RECOMMENDER", "recommender.dti_high_threshold",        "43",    "NUMBER",  "DTI (%) above which higher-limit cards are not recommended"},
            // ── REENGAGEMENT ─────────────────────────────────────────
            new Object[]{"REENGAGEMENT", "reengagement.initial_delay_hours",  "24",   "NUMBER",  "Hours after application abandonment before first re-engagement campaign is sent"},
            new Object[]{"REENGAGEMENT", "reengagement.followup_delay_hours", "72",   "NUMBER",  "Hours after initial re-engagement before follow-up campaign is sent"},
            new Object[]{"REENGAGEMENT", "reengagement.max_campaigns_per_app","3",    "NUMBER",  "Maximum number of re-engagement campaign messages per application"},
            new Object[]{"REENGAGEMENT", "reengagement.email_enabled",        "true", "BOOLEAN", "Enable email re-engagement campaigns"},
            new Object[]{"REENGAGEMENT", "reengagement.sms_enabled",          "false","BOOLEAN", "Enable SMS re-engagement campaigns"}
        );

        for (Object[] row : defaults) {
            String key = (String) row[1];
            if (!systemConfigurationRepository.existsByConfigKey(key)) {
                SystemConfiguration cfg = new SystemConfiguration();
                cfg.setCategory((String) row[0]);
                cfg.setConfigKey(key);
                cfg.setConfigValue((String) row[2]);
                cfg.setDataType((String) row[3]);
                cfg.setDescription((String) row[4]);
                cfg.setDefaultValue((String) row[2]);
                cfg.setLastModifiedBy("SYSTEM");
                systemConfigurationRepository.save(cfg);
            }
        }
    }

    @Override
    public List<SystemConfiguration> getAll() {
        return systemConfigurationRepository.findAll();
    }

    @Override
    public List<SystemConfiguration> getByCategory(String category) {
        return systemConfigurationRepository.findByCategory(category);
    }

    @Override
    public SystemConfiguration getByKey(String key) {
        return systemConfigurationRepository.findByConfigKey(key)
                .orElseThrow(() -> new IllegalArgumentException("Configuration not found: " + key));
    }

    @Override
    public SystemConfiguration update(String key, SystemConfigurationUpdateRequest request) {
        SystemConfiguration cfg = getByKey(key);
        cfg.setConfigValue(request.getConfigValue());
        cfg.setLastModifiedBy(request.getModifiedBy() != null ? request.getModifiedBy() : "INTERNAL_USER");
        return systemConfigurationRepository.saveAndFlush(cfg);
    }

    @Override
    public List<SystemConfiguration> bulkUpdate(SystemConfigurationUpdateRequest.BulkRequest request) {
        String modifiedBy = request.getModifiedBy() != null ? request.getModifiedBy() : "INTERNAL_USER";
        return request.getUpdates().stream().map(entry -> {
            SystemConfiguration cfg = getByKey(entry.getConfigKey());
            cfg.setConfigValue(entry.getConfigValue());
            cfg.setLastModifiedBy(modifiedBy);
            return systemConfigurationRepository.saveAndFlush(cfg);
        }).collect(Collectors.toList());
    }

    @Override
    public SystemConfiguration resetToDefault(String key) {
        SystemConfiguration cfg = getByKey(key);
        cfg.setConfigValue(cfg.getDefaultValue());
        cfg.setLastModifiedBy("SYSTEM_RESET");
        return systemConfigurationRepository.saveAndFlush(cfg);
    }
}
