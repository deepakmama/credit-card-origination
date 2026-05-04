package me.anichakra.poc.creditcard.application.test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import me.anichakra.poc.creditcard.application.domain.ConfigChangeRequest;
import me.anichakra.poc.creditcard.application.domain.ConfigChangeRequestAction;
import me.anichakra.poc.creditcard.application.domain.ConfigChangeSubmitRequest;
import me.anichakra.poc.pilot.framework.test.annotation.MicroserviceTest;
import me.anichakra.poc.pilot.framework.test.impl.MicroserviceTestRunner;
import me.anichakra.poc.pilot.framework.test.rest.api.AssertableHttpStatusCode;
import me.anichakra.poc.pilot.framework.test.rest.api.MockRestApi;
import me.anichakra.poc.pilot.framework.test.rest.api.RequestBody;
import me.anichakra.poc.pilot.framework.test.rest.api.RestApiResult;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.MethodSorters;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import javax.inject.Inject;

import static org.junit.Assert.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Integration tests for the ConfigChangeRequest workflow in cc-application-service.
 *
 * Tests exercise the full lifecycle: submit (PENDING_APPROVAL) -> approve/reject -> publish.
 * The @PostConstruct in DefaultSystemConfigurationService seeds SystemConfiguration rows
 * into the H2 test database, so config keys like "credit.cashback.min_credit_score" are
 * available for change-request submissions.
 *
 * Test ordering is enforced via @FixMethodOrder(MethodSorters.NAME_ASCENDING) so that
 * stateful flows (submit then approve, submit then reject) execute in the expected sequence.
 */
@MicroserviceTest
@RunWith(MicroserviceTestRunner.class)
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ConfigChangeRequestIntegrationTest {

    @Inject
    private MockRestApi mockApi;

    @Inject
    private MockMvc mockMvc;

    private static final ObjectMapper MAPPER = new ObjectMapper()
            .registerModule(new JavaTimeModule());

    // Stores IDs across ordered tests
    private static String approvalFlowRequestId;
    private static String rejectionFlowRequestId;

    // ──────────────────────────────────────────────────────────────────────
    // TEST 1: Submit a new config change request -> verify PENDING_APPROVAL
    // ──────────────────────────────────────────────────────────────────────
    @Test
    public void test01_submitConfigChangeRequest_returnsPendingApproval() throws Exception {
        RestApiResult<ConfigChangeRequest> result = mockApi
                .post("/config-change-request/credit.cashback.min_credit_score/submit")
                .call(new RequestBody("config_change_submit_in"));

        result.assertResult(AssertableHttpStatusCode.CREATED);

        String json = result.getJsonResponseAsString();
        ConfigChangeRequest response = MAPPER.readValue(json, ConfigChangeRequest.class);

        assertNotNull("Response ID should not be null", response.getId());
        assertEquals("Status should be PENDING_APPROVAL", "PENDING_APPROVAL", response.getStatus());
        assertEquals("Config key should match", "credit.cashback.min_credit_score", response.getConfigKey());
        assertEquals("Previous value should be seeded default", "650", response.getPreviousValue());
        assertEquals("Proposed value should match request", "700", response.getProposedValue());
        assertEquals("Requested by should match", "test-analyst", response.getRequestedBy());
        assertEquals("Category should come from SystemConfiguration", "CREDIT_DECISION", response.getCategory());
        assertNotNull("requestedAt should be set", response.getRequestedAt());

        // Store for subsequent approve test
        approvalFlowRequestId = response.getId().toString();
    }

    // ──────────────────────────────────────────────────────────────────────
    // TEST 2: Approve the pending request -> verify APPROVED status
    // ──────────────────────────────────────────────────────────────────────
    @Test
    public void test02_approvePendingRequest_returnsApproved() throws Exception {
        assertNotNull("Approval-flow request ID must be set by test01", approvalFlowRequestId);

        RestApiResult<ConfigChangeRequest> result = mockApi
                .post("/config-change-request/" + approvalFlowRequestId + "/approve")
                .call(new RequestBody("config_change_approve_in"));

        result.assertResult(AssertableHttpStatusCode.OK);

        String json = result.getJsonResponseAsString();
        ConfigChangeRequest response = MAPPER.readValue(json, ConfigChangeRequest.class);

        assertEquals("Status should be APPROVED", "APPROVED", response.getStatus());
        assertEquals("Reviewed by should match actor", "test-approver", response.getReviewedBy());
        assertNotNull("reviewedAt should be set", response.getReviewedAt());
        assertEquals("Review comments should match",
                "Approved: risk team confirmed threshold increase is appropriate",
                response.getReviewComments());
    }

    // ──────────────────────────────────────────────────────────────────────
    // TEST 3: Submit a second change request (different key) for rejection flow
    // ──────────────────────────────────────────────────────────────────────
    @Test
    public void test03_submitSecondRequest_forRejectionFlow() throws Exception {
        ConfigChangeSubmitRequest submitRequest = new ConfigChangeSubmitRequest();
        submitRequest.setProposedValue("55");
        submitRequest.setRequestedBy("test-analyst-2");
        submitRequest.setJustification("Increase max DTI for cash back");

        RestApiResult<ConfigChangeRequest> result = mockApi
                .post("/config-change-request/credit.cashback.max_dti_percent/submit")
                .call(new RequestBody(submitRequest));

        result.assertResult(AssertableHttpStatusCode.CREATED);

        String json = result.getJsonResponseAsString();
        ConfigChangeRequest response = MAPPER.readValue(json, ConfigChangeRequest.class);

        assertEquals("PENDING_APPROVAL", response.getStatus());
        assertEquals("credit.cashback.max_dti_percent", response.getConfigKey());
        assertEquals("50", response.getPreviousValue());
        assertEquals("55", response.getProposedValue());

        rejectionFlowRequestId = response.getId().toString();
    }

    // ──────────────────────────────────────────────────���───────────────────
    // TEST 4: Reject the pending request -> verify REJECTED status
    // ──────────────────────────────────────────────────────────────────────
    @Test
    public void test04_rejectPendingRequest_returnsRejected() throws Exception {
        assertNotNull("Rejection-flow request ID must be set by test03", rejectionFlowRequestId);

        RestApiResult<ConfigChangeRequest> result = mockApi
                .post("/config-change-request/" + rejectionFlowRequestId + "/reject")
                .call(new RequestBody("config_change_reject_in"));

        result.assertResult(AssertableHttpStatusCode.OK);

        String json = result.getJsonResponseAsString();
        ConfigChangeRequest response = MAPPER.readValue(json, ConfigChangeRequest.class);

        assertEquals("Status should be REJECTED", "REJECTED", response.getStatus());
        assertEquals("Reviewed by should match actor", "test-reviewer", response.getReviewedBy());
        assertNotNull("reviewedAt should be set", response.getReviewedAt());
        assertEquals("Rejection reason should be captured",
                "Rejected: proposed threshold change has not been reviewed by risk committee",
                response.getReviewComments());
    }

    // ──────────────────────────────────────────────────────────────────────
    // TEST 5: List all change requests -> verify both appear
    // ──────────────────────────────────────────────────────────────────────
    @Test
    public void test05_listAllChangeRequests_returnsBothRequests() throws Exception {
        RestApiResult<ConfigChangeRequest[]> result = mockApi
                .get("/config-change-request")
                .call();

        result.assertResult(AssertableHttpStatusCode.OK);

        String json = result.getJsonResponseAsString();
        ConfigChangeRequest[] responses = MAPPER.readValue(json, ConfigChangeRequest[].class);

        assertTrue("Should return at least 2 change requests", responses.length >= 2);
    }

    // ──────────────────────────────────────────────────────────────────────
    // TEST 6: List by status filter -> verify only matching status returned
    // ──────────────────────────────────────────────────────────────────────
    @Test
    public void test06_listByStatus_returnsFilteredResults() throws Exception {
        // Query for APPROVED requests
        String json = mockMvc.perform(get("/config-change-request")
                        .param("status", "APPROVED")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        ConfigChangeRequest[] approved = MAPPER.readValue(json, ConfigChangeRequest[].class);
        assertTrue("Should have at least 1 APPROVED request", approved.length >= 1);
        for (ConfigChangeRequest r : approved) {
            assertEquals("All returned requests should be APPROVED", "APPROVED", r.getStatus());
        }

        // Query for REJECTED requests
        String rejectedJson = mockMvc.perform(get("/config-change-request")
                        .param("status", "REJECTED")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        ConfigChangeRequest[] rejected = MAPPER.readValue(rejectedJson, ConfigChangeRequest[].class);
        assertTrue("Should have at least 1 REJECTED request", rejected.length >= 1);
        for (ConfigChangeRequest r : rejected) {
            assertEquals("All returned requests should be REJECTED", "REJECTED", r.getStatus());
        }
    }

    // ──────────────────────────────────────────────────────────────────────
    // TEST 7: Submit duplicate pending request for same key -> verify error
    // ──────────────────────────────────────────────────────────────────────
    @Test
    public void test07_submitDuplicate_whenPendingExists_returnsError() throws Exception {
        // First, submit a new pending request on a fresh key
        // Seeded value for credit.balance_transfer.max_dti_percent is "45"
        ConfigChangeSubmitRequest firstSubmit = new ConfigChangeSubmitRequest();
        firstSubmit.setProposedValue("40");
        firstSubmit.setRequestedBy("test-analyst");
        firstSubmit.setJustification("Lower DTI threshold for balance transfer");

        mockApi.post("/config-change-request/credit.balance_transfer.max_dti_percent/submit")
                .call(new RequestBody(firstSubmit))
                .assertResult(AssertableHttpStatusCode.CREATED);

        // Now attempt to submit another pending request for the same key
        ConfigChangeSubmitRequest duplicateSubmit = new ConfigChangeSubmitRequest();
        duplicateSubmit.setProposedValue("40");
        duplicateSubmit.setRequestedBy("test-analyst-2");
        duplicateSubmit.setJustification("Attempting duplicate pending submission");

        // This should fail because a PENDING_APPROVAL request already exists
        String errorJson = mockMvc.perform(post("/config-change-request/credit.balance_transfer.max_dti_percent/submit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(MAPPER.writeValueAsString(duplicateSubmit))
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andReturn().getResponse().getContentAsString();

        assertTrue("Error message should mention pending change request",
                errorJson.contains("pending change request already exists"));
    }

    // ──────────────────────────────────────────────────────────────────────
    // TEST 8: Submit same value as current -> verify error
    // ──────────────────────────────────────────────────────────────────────
    @Test
    public void test08_submitSameValueAsCurrent_returnsError() throws Exception {
        // The seeded value for credit.cashback.apr_percent is "21.99"
        String errorJson = mockMvc.perform(
                        post("/config-change-request/credit.cashback.apr_percent/submit")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("{\"proposedValue\":\"21.99\",\"requestedBy\":\"test-analyst\",\"justification\":\"no-op\"}")
                                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andReturn().getResponse().getContentAsString();

        assertTrue("Error should indicate no change needed",
                errorJson.contains("same as the current value"));
    }

    // ──────────────────────────────────────────────────────────────────────
    // TEST 9: Submit for nonexistent config key -> verify error
    // ──────────────────────────────────────────────────────────────────────
    @Test
    public void test09_submitForNonexistentKey_returnsError() throws Exception {
        ConfigChangeSubmitRequest request = new ConfigChangeSubmitRequest();
        request.setProposedValue("999");
        request.setRequestedBy("test-analyst");

        String errorJson = mockMvc.perform(
                        post("/config-change-request/nonexistent.config.key/submit")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(MAPPER.writeValueAsString(request))
                                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andReturn().getResponse().getContentAsString();

        assertTrue("Error should mention configuration not found",
                errorJson.contains("Configuration not found"));
    }

    // ──────────────────────────────────────────────────────────────────────
    // TEST 10: Reject without comments -> verify error (comments required)
    // ──────────────────────────────────────────────────────────────────────
    @Test
    public void test10_rejectWithoutComments_returnsError() throws Exception {
        // Submit a fresh change request
        ConfigChangeSubmitRequest submitReq = new ConfigChangeSubmitRequest();
        submitReq.setProposedValue("30000");
        submitReq.setRequestedBy("test-analyst");
        submitReq.setJustification("Lower income threshold for standard offers");

        RestApiResult<ConfigChangeRequest> submitResult = mockApi
                .post("/config-change-request/offer.standard_min_income/submit")
                .call(new RequestBody(submitReq));
        submitResult.assertResult(AssertableHttpStatusCode.CREATED);

        ConfigChangeRequest submitted = MAPPER.readValue(
                submitResult.getJsonResponseAsString(), ConfigChangeRequest.class);

        // Attempt to reject without comments
        String errorJson = mockMvc.perform(
                        post("/config-change-request/" + submitted.getId() + "/reject")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("{\"actor\":\"test-reviewer\",\"comments\":\"\"}")
                                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andReturn().getResponse().getContentAsString();

        assertTrue("Error should require rejection reason",
                errorJson.contains("reason is required"));
    }

    // ──────────────────────────────────────────────────────────────────────
    // TEST 11: Approve an already-approved request -> verify error
    // ──────────────────────────────────────────────────────────────────────
    @Test
    public void test11_approveAlreadyApproved_returnsError() throws Exception {
        assertNotNull("Approval-flow request ID must be set by test01", approvalFlowRequestId);

        // The request from test01/02 is already APPROVED
        ConfigChangeRequestAction action = new ConfigChangeRequestAction();
        action.setActor("test-approver-2");
        action.setComments("Attempting double approve");

        String errorJson = mockMvc.perform(
                        post("/config-change-request/" + approvalFlowRequestId + "/approve")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(MAPPER.writeValueAsString(action))
                                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andReturn().getResponse().getContentAsString();

        assertTrue("Error should mention wrong status",
                errorJson.contains("Cannot approve") || errorJson.contains("Expected: PENDING_APPROVAL"));
    }

    // ──────────────────────────────────────────────────────────────────────
    // TEST 12: Publish an approved request -> verify PUBLISHED status
    // ──────────────────────────────────────────────────────────────────────
    @Test
    public void test12_publishApprovedRequest_returnsPublished() throws Exception {
        assertNotNull("Approval-flow request ID must be set by test01", approvalFlowRequestId);

        // The request from test02 is APPROVED -- publish it
        String json = mockMvc.perform(
                        post("/config-change-request/" + approvalFlowRequestId + "/publish")
                                .param("publishedBy", "test-deployer")
                                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        ConfigChangeRequest response = MAPPER.readValue(json, ConfigChangeRequest.class);
        assertEquals("Status should be PUBLISHED", "PUBLISHED", response.getStatus());
        assertEquals("Published by should match", "test-deployer", response.getPublishedBy());
        assertNotNull("publishedAt should be set", response.getPublishedAt());
    }
}
