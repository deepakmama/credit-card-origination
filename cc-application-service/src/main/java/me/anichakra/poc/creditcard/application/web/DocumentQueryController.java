package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import me.anichakra.poc.creditcard.application.domain.ApplicationDocument;
import me.anichakra.poc.creditcard.application.service.DocumentQueryService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
@Tag(name = "Document Queries", description = "Retrieve documents associated with credit card applications")
public class DocumentQueryController {

    @Inject
    private DocumentQueryService documentQueryService;

    @GetMapping("/{applicationId}/documents")
    @ResponseBody
    @Operation(summary = "Get documents for an application", description = "Retrieves all uploaded documents for a specific credit card application.")
    @ApiResponse(responseCode = "200", description = "List of documents for the application")
    public List<ApplicationDocument> getDocuments(@PathVariable UUID applicationId) {
        return documentQueryService.getDocuments(applicationId);
    }
}
