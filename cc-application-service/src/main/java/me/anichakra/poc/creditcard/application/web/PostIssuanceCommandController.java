package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.AuthUserRequest;
import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.service.PostIssuanceService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
@Tag(name = "Post-Issuance Commands", description = "Post-issuance actions: authorized users and balance transfers")
public class PostIssuanceCommandController {

    @Inject
    private PostIssuanceService postIssuanceService;

    @PostMapping("/{id}/auth-user")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    @Operation(summary = "Add an authorized user", description = "Adds an authorized user to an issued credit card account.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Authorized user added successfully"),
            @ApiResponse(responseCode = "400", description = "Application not found or card not yet issued")
    })
    public CardApplication addAuthUser(@PathVariable UUID id, @RequestBody AuthUserRequest request) {
        return postIssuanceService.addAuthUser(id, request);
    }

    @PostMapping("/{id}/auth-user/skip")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    @Operation(summary = "Skip adding authorized user", description = "Skips the authorized user step in the post-issuance welcome journey.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Authorized user step skipped"),
            @ApiResponse(responseCode = "400", description = "Application not found")
    })
    public CardApplication skipAuthUser(@PathVariable UUID id) {
        return postIssuanceService.skipAuthUser(id);
    }

    @PostMapping("/{id}/balance-transfer")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    @Operation(summary = "Initiate a balance transfer", description = "Initiates a balance transfer from an existing credit card to the newly issued card.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Balance transfer initiated successfully"),
            @ApiResponse(responseCode = "400", description = "Application not found or card not yet issued")
    })
    public CardApplication initiateBalanceTransfer(@PathVariable UUID id) {
        return postIssuanceService.initiateBalanceTransfer(id);
    }
}
