package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.service.CardActivationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
@Tag(name = "Card Activation", description = "Activate issued credit cards")
public class CardActivationCommandController {

    @Inject
    private CardActivationService cardActivationService;

    @PostMapping("/{id}/activate")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    @Operation(summary = "Activate a credit card", description = "Activates an issued credit card, enabling it for transactions.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Card activated successfully"),
            @ApiResponse(responseCode = "400", description = "Application not found or card not yet issued")
    })
    public CardApplication activate(@PathVariable UUID id) {
        return cardActivationService.activate(id);
    }
}
