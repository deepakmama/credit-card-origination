package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.AbTestExperiment;
import me.anichakra.poc.creditcard.application.domain.AbTestVariant;
import me.anichakra.poc.creditcard.application.service.AbTestService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.UUID;

@RestController
@RequestMapping("/ab-test")
@Tag(name = "A/B Test Commands", description = "Create and manage A/B test experiments for credit card origination")
public class AbTestCommandController {

    @Inject
    private AbTestService abTestService;

    @PostMapping("/experiment")
    @ResponseStatus(HttpStatus.CREATED)
    @ResponseBody
    @Operation(summary = "Create an experiment", description = "Creates a new A/B test experiment with a name, description, and target metric.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Experiment created"),
            @ApiResponse(responseCode = "400", description = "Invalid experiment data")
    })
    public AbTestExperiment createExperiment(@RequestBody AbTestExperiment experiment) {
        return abTestService.createExperiment(experiment);
    }

    @PostMapping("/experiment/{id}/variant")
    @ResponseStatus(HttpStatus.CREATED)
    @ResponseBody
    @Operation(summary = "Add a variant to an experiment", description = "Adds a new variant (control or treatment) with a traffic allocation percentage to an experiment.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Variant added to experiment"),
            @ApiResponse(responseCode = "400", description = "Experiment not found or invalid variant data")
    })
    public AbTestVariant addVariant(@PathVariable UUID id, @RequestBody AbTestVariant variant) {
        return abTestService.addVariant(id, variant);
    }

    @PostMapping("/experiment/{id}/activate")
    @ResponseBody
    @Operation(summary = "Activate an experiment", description = "Activates a draft experiment, starting traffic allocation to its variants.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Experiment activated"),
            @ApiResponse(responseCode = "400", description = "Experiment not found or already active")
    })
    public AbTestExperiment activate(@PathVariable UUID id) {
        return abTestService.activate(id);
    }

    @PostMapping("/experiment/{id}/pause")
    @ResponseBody
    @Operation(summary = "Pause an experiment", description = "Pauses an active experiment, stopping new traffic allocation.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Experiment paused"),
            @ApiResponse(responseCode = "400", description = "Experiment not found or not active")
    })
    public AbTestExperiment pause(@PathVariable UUID id) {
        return abTestService.pause(id);
    }

    @PostMapping("/experiment/{id}/complete")
    @ResponseBody
    @Operation(summary = "Complete an experiment", description = "Marks an experiment as completed, finalizing results and stopping all traffic allocation.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Experiment completed"),
            @ApiResponse(responseCode = "400", description = "Experiment not found")
    })
    public AbTestExperiment complete(@PathVariable UUID id) {
        return abTestService.complete(id);
    }
}
