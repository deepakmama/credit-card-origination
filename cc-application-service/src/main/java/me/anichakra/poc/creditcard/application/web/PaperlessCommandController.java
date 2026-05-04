package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.CardApplication;
import me.anichakra.poc.creditcard.application.repo.CardApplicationRepository;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
@Tag(name = "Paperless Enrollment", description = "Enroll in and cancel paperless statements")
public class PaperlessCommandController {

    @Inject
    private CardApplicationRepository cardApplicationRepository;

    @PostMapping("/{id}/paperless")
    @ResponseBody
    @Operation(summary = "Enroll in paperless statements", description = "Enrolls a credit card account in paperless electronic statements.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Enrolled in paperless statements"),
            @ApiResponse(responseCode = "400", description = "Application not found")
    })
    public CardApplication enroll(@PathVariable UUID id) {
        CardApplication app = cardApplicationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Application not found: " + id));
        app.setPaperlessEnrolled(true);
        app.setPaperlessEnrolledAt(LocalDateTime.now());
        return cardApplicationRepository.saveAndFlush(app);
    }

    @PostMapping("/{id}/paperless/cancel")
    @ResponseBody
    @Operation(summary = "Cancel paperless statements", description = "Cancels paperless enrollment and reverts to paper statements.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Paperless enrollment cancelled"),
            @ApiResponse(responseCode = "400", description = "Application not found")
    })
    public CardApplication cancel(@PathVariable UUID id) {
        CardApplication app = cardApplicationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Application not found: " + id));
        app.setPaperlessEnrolled(false);
        app.setPaperlessEnrolledAt(null);
        return cardApplicationRepository.saveAndFlush(app);
    }
}
