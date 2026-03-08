package me.anichakra.poc.creditcard.authuser.web;

import me.anichakra.poc.creditcard.authuser.domain.AuthorizedUser;
import me.anichakra.poc.creditcard.authuser.domain.CardApplicationInput;
import me.anichakra.poc.creditcard.authuser.service.AuthUserCommandService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;

@RestController
@RequestMapping("/auth-user")
public class AuthUserCommandController {

    @Inject
    private AuthUserCommandService authUserCommandService;

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public AuthorizedUser addAuthUser(@RequestBody CardApplicationInput input) {
        return authUserCommandService.addAuthUser(input);
    }
}
