package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.AbTestExperiment;
import me.anichakra.poc.creditcard.application.domain.AbTestVariant;
import me.anichakra.poc.creditcard.application.service.AbTestService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.UUID;

@RestController
@RequestMapping("/ab-test")
public class AbTestCommandController {

    @Inject
    private AbTestService abTestService;

    @PostMapping("/experiment")
    @ResponseStatus(HttpStatus.CREATED)
    @ResponseBody
    public AbTestExperiment createExperiment(@RequestBody AbTestExperiment experiment) {
        return abTestService.createExperiment(experiment);
    }

    @PostMapping("/experiment/{id}/variant")
    @ResponseStatus(HttpStatus.CREATED)
    @ResponseBody
    public AbTestVariant addVariant(@PathVariable UUID id, @RequestBody AbTestVariant variant) {
        return abTestService.addVariant(id, variant);
    }

    @PostMapping("/experiment/{id}/activate")
    @ResponseBody
    public AbTestExperiment activate(@PathVariable UUID id) {
        return abTestService.activate(id);
    }

    @PostMapping("/experiment/{id}/pause")
    @ResponseBody
    public AbTestExperiment pause(@PathVariable UUID id) {
        return abTestService.pause(id);
    }

    @PostMapping("/experiment/{id}/complete")
    @ResponseBody
    public AbTestExperiment complete(@PathVariable UUID id) {
        return abTestService.complete(id);
    }
}
