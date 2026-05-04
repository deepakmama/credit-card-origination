package me.anichakra.poc.creditcard.application.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Document Commands", description = "Upload documents and update OCR results for credit card applications")
public class DocumentCommandController {

    @Inject
    private DocumentCommandService documentCommandService;

    @PostMapping("/{applicationId}/documents")
    @ResponseStatus(HttpStatus.CREATED)
    @ResponseBody
    @Operation(summary = "Upload a document", description = "Uploads a document (e.g., pay stub, ID, tax return) for a credit card application.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Document uploaded successfully"),
            @ApiResponse(responseCode = "400", description = "Application not found or invalid document type")
    })
    public ApplicationDocument upload(
            @PathVariable UUID applicationId,
            @RequestParam("documentType") String documentType,
            @RequestParam("file") MultipartFile file) {
        return documentCommandService.upload(applicationId, documentType, file);
    }

    @PatchMapping("/{applicationId}/documents/{docId}/ocr")
    @ResponseBody
    @Operation(summary = "Update OCR results for a document", description = "Updates the OCR extracted text, confidence score, and status for a previously uploaded document.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "OCR results updated successfully"),
            @ApiResponse(responseCode = "400", description = "Document not found")
    })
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
