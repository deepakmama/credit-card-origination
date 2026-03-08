package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.domain.ReprocessRequest;
import me.anichakra.poc.creditcard.application.service.PipelineOrchestrationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import javax.validation.Valid;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
public class CardApplicationCommandController {

    @Inject
    private PipelineOrchestrationService pipelineOrchestrationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @ResponseBody
    public CardApplication submitApplication(@Valid @RequestBody CardApplication cardApplication) {
        return pipelineOrchestrationService.orchestrate(cardApplication);
    }

    @PostMapping("/{id}/reprocess")
    @ResponseBody
    public CardApplication reprocess(@PathVariable UUID id, @RequestBody ReprocessRequest request) {
        return pipelineOrchestrationService.reprocess(id, request);
    }
}
