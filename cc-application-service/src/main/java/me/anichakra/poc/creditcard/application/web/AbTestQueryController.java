package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.AbTestExperiment;
import me.anichakra.poc.creditcard.application.domain.AbTestResultSummary;
import me.anichakra.poc.creditcard.application.service.AbTestService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/ab-test")
@Tag(name = "A/B Test Queries", description = "Retrieve A/B test experiments and results")
public class AbTestQueryController {

    @Inject
    private AbTestService abTestService;

    @GetMapping("/experiment")
    @ResponseBody
    @Operation(summary = "Get all experiments", description = "Retrieves all A/B test experiments.")
    @ApiResponse(responseCode = "200", description = "List of all experiments")
    public List<AbTestExperiment> getAllExperiments() {
        return abTestService.getAllExperiments();
    }

    @GetMapping("/experiment/{id}")
    @ResponseBody
    @Operation(summary = "Get experiment by ID", description = "Retrieves a single A/B test experiment with its variants.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Experiment found"),
            @ApiResponse(responseCode = "400", description = "Experiment not found")
    })
    public AbTestExperiment getExperiment(@PathVariable UUID id) {
        return abTestService.getExperiment(id);
    }

    @GetMapping("/experiment/{id}/results")
    @ResponseBody
    @Operation(summary = "Get experiment results", description = "Retrieves the results summary for an A/B test experiment, including per-variant metrics and statistical significance.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Experiment results returned"),
            @ApiResponse(responseCode = "400", description = "Experiment not found")
    })
    public AbTestResultSummary getResults(@PathVariable UUID id) {
        return abTestService.getResults(id);
    }
}
