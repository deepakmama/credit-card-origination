package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.AuditEvent;
import me.anichakra.poc.creditcard.application.service.AuditEventService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
@Tag(name = "Audit Trail", description = "Retrieve audit events for credit card applications")
public class AuditEventQueryController {

    @Inject
    private AuditEventService auditEventService;

    @GetMapping("/{id}/audit")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    @Operation(summary = "Get audit trail", description = "Retrieves the full audit trail of events (status changes, decisions, actions) for a credit card application.")
    @ApiResponse(responseCode = "200", description = "List of audit events for the application")
    public List<AuditEvent> getAuditTrail(@PathVariable UUID id) {
        return auditEventService.getByApplicationId(id);
    }
}
