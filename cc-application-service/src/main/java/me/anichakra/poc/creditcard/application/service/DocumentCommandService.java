package me.anichakra.poc.creditcard.application.service;

import me.anichakra.poc.creditcard.application.domain.ApplicationDocument;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

public interface DocumentCommandService {
    ApplicationDocument upload(UUID applicationId, String documentType, MultipartFile file);
    ApplicationDocument updateOcr(UUID docId, String extractedText, Double confidence, String ocrStatus);
}
