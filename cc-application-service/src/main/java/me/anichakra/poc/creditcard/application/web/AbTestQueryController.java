package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.AbTestExperiment;
import me.anichakra.poc.creditcard.application.domain.AbTestResultSummary;
import me.anichakra.poc.creditcard.application.service.AbTestService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/ab-test")
public class AbTestQueryController {

    @Inject
    private AbTestService abTestService;

    @GetMapping("/experiment")
    @ResponseBody
    public List<AbTestExperiment> getAllExperiments() {
        return abTestService.getAllExperiments();
    }

    @GetMapping("/experiment/{id}")
    @ResponseBody
    public AbTestExperiment getExperiment(@PathVariable UUID id) {
        return abTestService.getExperiment(id);
    }

    @GetMapping("/experiment/{id}/results")
    @ResponseBody
    public AbTestResultSummary getResults(@PathVariable UUID id) {
        return abTestService.getResults(id);
    }
}
