package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.SystemConfiguration;
import me.anichakra.poc.creditcard.application.domain.SystemConfigurationUpdateRequest;
import me.anichakra.poc.creditcard.application.service.SystemConfigurationService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;

@RestController
@RequestMapping("/system-config")
public class SystemConfigurationCommandController {

    @Inject
    private SystemConfigurationService systemConfigurationService;

    @PutMapping("/{key}")
    @ResponseBody
    public SystemConfiguration update(@PathVariable String key,
                                      @RequestBody SystemConfigurationUpdateRequest request) {
        return systemConfigurationService.update(key, request);
    }

    @PostMapping("/bulk")
    @ResponseBody
    public List<SystemConfiguration> bulkUpdate(@RequestBody SystemConfigurationUpdateRequest.BulkRequest request) {
        return systemConfigurationService.bulkUpdate(request);
    }

    @PostMapping("/{key}/reset")
    @ResponseBody
    public SystemConfiguration resetToDefault(@PathVariable String key) {
        return systemConfigurationService.resetToDefault(key);
    }
}
