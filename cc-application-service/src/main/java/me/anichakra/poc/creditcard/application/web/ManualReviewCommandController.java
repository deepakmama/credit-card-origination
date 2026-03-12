package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.domain.ManualReviewApproveRequest;
import me.anichakra.poc.creditcard.application.domain.ManualReviewDenyRequest;
import me.anichakra.poc.creditcard.application.service.ManualReviewService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
public class ManualReviewCommandController {

    @Inject
    private ManualReviewService manualReviewService;

    @PostMapping("/{id}/approve")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public CardApplication approve(@PathVariable UUID id,
                                   @RequestBody ManualReviewApproveRequest request) {
        return manualReviewService.approve(id, request);
    }

    @PostMapping("/{id}/deny")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public CardApplication deny(@PathVariable UUID id,
                                @RequestBody ManualReviewDenyRequest request) {
        return manualReviewService.deny(id, request);
    }
}
