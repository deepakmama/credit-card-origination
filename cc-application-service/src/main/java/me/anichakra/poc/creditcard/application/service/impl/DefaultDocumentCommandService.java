package me.anichakra.poc.creditcard.application.service.impl;

import me.anichakra.poc.creditcard.application.domain.ApplicationDocument;
import me.anichakra.poc.creditcard.application.repo.ApplicationDocumentRepository;
import me.anichakra.poc.creditcard.application.service.DocumentCommandService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;
import org.springframework.web.multipart.MultipartFile;

import javax.inject.Inject;
import java.io.IOException;
import java.util.UUID;

@CommandService
public class DefaultDocumentCommandService implements DocumentCommandService {

    @Inject
    private ApplicationDocumentRepository applicationDocumentRepository;

    @Override
    public ApplicationDocument updateOcr(UUID docId, String extractedText, Double confidence, String ocrStatus) {
        ApplicationDocument doc = applicationDocumentRepository.findById(docId)
                .orElseThrow(() -> new RuntimeException("Document not found: " + docId));
        doc.setExtractedText(extractedText);
        doc.setOcrConfidence(confidence);
        doc.setOcrStatus(ocrStatus);
        return applicationDocumentRepository.saveAndFlush(doc);
    }

    @Override
    public ApplicationDocument upload(UUID applicationId, String documentType, MultipartFile file) {
        try {
            ApplicationDocument doc = new ApplicationDocument();
            doc.setApplicationId(applicationId);
            doc.setDocumentType(documentType);
            doc.setFileName(file.getOriginalFilename());
            doc.setContentType(file.getContentType());
            doc.setContent(file.getBytes());
            return applicationDocumentRepository.saveAndFlush(doc);
        } catch (IOException e) {
            throw new RuntimeException("Failed to store document: " + e.getMessage(), e);
        }
    }
}
