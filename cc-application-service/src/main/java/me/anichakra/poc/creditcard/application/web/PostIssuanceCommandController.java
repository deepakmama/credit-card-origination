package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.AuthUserRequest;
import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.service.PostIssuanceService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
public class PostIssuanceCommandController {

    @Inject
    private PostIssuanceService postIssuanceService;

    @PostMapping("/{id}/auth-user")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public CardApplication addAuthUser(@PathVariable UUID id, @RequestBody AuthUserRequest request) {
        return postIssuanceService.addAuthUser(id, request);
    }

    @PostMapping("/{id}/auth-user/skip")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public CardApplication skipAuthUser(@PathVariable UUID id) {
        return postIssuanceService.skipAuthUser(id);
    }

    @PostMapping("/{id}/balance-transfer")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public CardApplication initiateBalanceTransfer(@PathVariable UUID id) {
        return postIssuanceService.initiateBalanceTransfer(id);
    }
}
