package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.repo.CardApplicationRepository;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
public class PaperlessCommandController {

    @Inject
    private CardApplicationRepository cardApplicationRepository;

    @PostMapping("/{id}/paperless")
    @ResponseBody
    public CardApplication enroll(@PathVariable UUID id) {
        CardApplication app = cardApplicationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Application not found: " + id));
        app.setPaperlessEnrolled(true);
        app.setPaperlessEnrolledAt(LocalDateTime.now());
        return cardApplicationRepository.saveAndFlush(app);
    }

    @PostMapping("/{id}/paperless/cancel")
    @ResponseBody
    public CardApplication cancel(@PathVariable UUID id) {
        CardApplication app = cardApplicationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Application not found: " + id));
        app.setPaperlessEnrolled(false);
        app.setPaperlessEnrolledAt(null);
        return cardApplicationRepository.saveAndFlush(app);
    }
}
