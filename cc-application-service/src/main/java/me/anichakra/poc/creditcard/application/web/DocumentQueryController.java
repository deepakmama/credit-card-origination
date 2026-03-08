package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.ApplicationDocument;
import me.anichakra.poc.creditcard.application.service.DocumentQueryService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
public class DocumentQueryController {

    @Inject
    private DocumentQueryService documentQueryService;

    @GetMapping("/{applicationId}/documents")
    @ResponseBody
    public List<ApplicationDocument> getDocuments(@PathVariable UUID applicationId) {
        return documentQueryService.getDocuments(applicationId);
    }
}
