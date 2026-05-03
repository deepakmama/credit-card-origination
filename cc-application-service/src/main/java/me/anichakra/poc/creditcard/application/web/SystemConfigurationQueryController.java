package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.SystemConfiguration;
import me.anichakra.poc.creditcard.application.service.SystemConfigurationService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;

@RestController
@RequestMapping("/system-config")
public class SystemConfigurationQueryController {

    @Inject
    private SystemConfigurationService systemConfigurationService;

    @GetMapping
    @ResponseBody
    public List<SystemConfiguration> getAll(@RequestParam(required = false) String category) {
        if (category != null && !category.isBlank()) {
            return systemConfigurationService.getByCategory(category);
        }
        return systemConfigurationService.getAll();
    }

    @GetMapping("/{key}")
    @ResponseBody
    public SystemConfiguration getByKey(@PathVariable String key) {
        return systemConfigurationService.getByKey(key);
    }
}
