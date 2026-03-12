package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.AuditEvent;
import me.anichakra.poc.creditcard.application.service.AuditEventService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
public class AuditEventQueryController {

    @Inject
    private AuditEventService auditEventService;

    @GetMapping("/{id}/audit")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public List<AuditEvent> getAuditTrail(@PathVariable UUID id) {
        return auditEventService.getByApplicationId(id);
    }
}
