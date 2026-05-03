package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.ConfigChangeRequest;
import me.anichakra.poc.creditcard.application.domain.ConfigChangeRequestAction;
import me.anichakra.poc.creditcard.application.domain.ConfigChangeSubmitRequest;
import me.anichakra.poc.creditcard.application.service.ConfigChangeRequestService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/config-change-request")
public class ConfigChangeRequestCommandController {

    @Inject
    private ConfigChangeRequestService configChangeRequestService;

    @PostMapping("/{configKey}/submit")
    @ResponseStatus(HttpStatus.CREATED)
    @ResponseBody
    public ConfigChangeRequest submit(@PathVariable String configKey,
                                      @RequestBody ConfigChangeSubmitRequest request) {
        return configChangeRequestService.submit(configKey, request);
    }

    @PostMapping("/{id}/approve")
    @ResponseBody
    public ConfigChangeRequest approve(@PathVariable UUID id,
                                       @RequestBody ConfigChangeRequestAction action) {
        return configChangeRequestService.approve(id, action);
    }

    @PostMapping("/{id}/reject")
    @ResponseBody
    public ConfigChangeRequest reject(@PathVariable UUID id,
                                      @RequestBody ConfigChangeRequestAction action) {
        return configChangeRequestService.reject(id, action);
    }

    @PostMapping("/{id}/publish")
    @ResponseBody
    public ConfigChangeRequest publish(@PathVariable UUID id,
                                       @RequestParam(required = false) String publishedBy) {
        return configChangeRequestService.publish(id, publishedBy);
    }

    @PostMapping("/publish-all")
    @ResponseBody
    public List<ConfigChangeRequest> publishAll(@RequestParam(required = false) String publishedBy) {
        return configChangeRequestService.publishAll(publishedBy);
    }
}
