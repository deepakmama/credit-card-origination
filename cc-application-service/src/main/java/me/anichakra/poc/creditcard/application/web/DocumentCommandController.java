package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.ApplicationDocument;
import me.anichakra.poc.creditcard.application.service.DocumentCommandService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.inject.Inject;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
public class DocumentCommandController {

    @Inject
    private DocumentCommandService documentCommandService;

    @PostMapping("/{applicationId}/documents")
    @ResponseStatus(HttpStatus.CREATED)
    @ResponseBody
    public ApplicationDocument upload(
            @PathVariable UUID applicationId,
            @RequestParam("documentType") String documentType,
            @RequestParam("file") MultipartFile file) {
        return documentCommandService.upload(applicationId, documentType, file);
    }

    @PatchMapping("/{applicationId}/documents/{docId}/ocr")
    @ResponseBody
    public ApplicationDocument updateOcr(
            @PathVariable UUID applicationId,
            @PathVariable UUID docId,
            @RequestBody Map<String, Object> body) {
        String extractedText = (String) body.get("extractedText");
        Double confidence = body.get("confidence") != null ? ((Number) body.get("confidence")).doubleValue() : null;
        String ocrStatus = (String) body.get("ocrStatus");
        return documentCommandService.updateOcr(docId, extractedText, confidence, ocrStatus);
    }
}
