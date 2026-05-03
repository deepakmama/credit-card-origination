package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.ConfigChangeRequest;
import me.anichakra.poc.creditcard.application.service.ConfigChangeRequestService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;

@RestController
@RequestMapping("/config-change-request")
public class ConfigChangeRequestQueryController {

    @Inject
    private ConfigChangeRequestService configChangeRequestService;

    @GetMapping
    @ResponseBody
    public List<ConfigChangeRequest> getAll(@RequestParam(required = false) String status) {
        if (status != null && !status.isBlank()) {
            return configChangeRequestService.getByStatus(status.toUpperCase());
        }
        return configChangeRequestService.getAll();
    }
}
