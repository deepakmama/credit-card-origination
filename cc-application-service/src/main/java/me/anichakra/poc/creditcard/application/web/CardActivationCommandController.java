package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.service.CardActivationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
public class CardActivationCommandController {

    @Inject
    private CardActivationService cardActivationService;

    @PostMapping("/{id}/activate")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public CardApplication activate(@PathVariable UUID id) {
        return cardActivationService.activate(id);
    }
}
