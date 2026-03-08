package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.service.CardApplicationQueryService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
public class CardApplicationQueryController {

    @Inject
    private CardApplicationQueryService cardApplicationQueryService;

    @GetMapping
    @ResponseBody
    public List<CardApplication> getAll() {
        return cardApplicationQueryService.getAll();
    }

    @GetMapping("/{id}")
    @ResponseBody
    public CardApplication getById(@PathVariable UUID id) {
        return cardApplicationQueryService.getById(id);
    }
}
