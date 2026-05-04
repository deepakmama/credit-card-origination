package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.service.CardApplicationQueryService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
@Tag(name = "Card Application Queries", description = "Retrieve credit card applications")
public class CardApplicationQueryController {

    @Inject
    private CardApplicationQueryService cardApplicationQueryService;

    @GetMapping
    @ResponseBody
    @Operation(summary = "Get all applications", description = "Retrieves all credit card applications ordered by submission date.")
    @ApiResponse(responseCode = "200", description = "List of all applications")
    public List<CardApplication> getAll() {
        return cardApplicationQueryService.getAll();
    }

    @GetMapping("/{id}")
    @ResponseBody
    @Operation(summary = "Get application by ID", description = "Retrieves a single credit card application by its unique identifier.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Application found"),
            @ApiResponse(responseCode = "400", description = "Application not found")
    })
    public CardApplication getById(@PathVariable UUID id) {
        return cardApplicationQueryService.getById(id);
    }
}
