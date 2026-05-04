package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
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
@Tag(name = "Spend Control Queries", description = "Retrieve spending controls for credit card accounts")
public class SpendControlQueryController {

    @Inject
    private SpendControlService spendControlService;

    @GetMapping("/{id}/spend-controls")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    @Operation(summary = "Get spend controls", description = "Retrieves all spending controls configured for a credit card application.")
    @ApiResponse(responseCode = "200", description = "List of spend controls for the application")
    public List<SpendControl> getSpendControls(@PathVariable UUID id) {
        return spendControlService.getByApplicationId(id);
    }
}
