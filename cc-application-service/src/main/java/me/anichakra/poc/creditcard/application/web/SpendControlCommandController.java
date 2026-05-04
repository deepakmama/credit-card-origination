package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.SpendControl;
import me.anichakra.poc.creditcard.application.service.SpendControlService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
@Tag(name = "Spend Control Commands", description = "Configure spending controls and limits for credit card accounts")
public class SpendControlCommandController {

    @Inject
    private SpendControlService spendControlService;

    @PostMapping("/{id}/spend-controls")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    @Operation(summary = "Save spend controls", description = "Saves or updates the spending controls (category limits, merchant restrictions) for a credit card application.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Spend controls saved successfully"),
            @ApiResponse(responseCode = "400", description = "Application not found")
    })
    public List<SpendControl> saveSpendControls(@PathVariable UUID id,
                                                @RequestBody List<SpendControl> controls) {
        return spendControlService.saveAll(id, controls);
    }
}
