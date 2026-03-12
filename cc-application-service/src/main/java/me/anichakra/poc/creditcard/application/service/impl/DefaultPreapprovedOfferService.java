package me.anichakra.poc.creditcard.application.service.impl;

import me.anichakra.poc.creditcard.application.domain.*;
import me.anichakra.poc.creditcard.application.repo.CardApplicationRepository;
import me.anichakra.poc.creditcard.application.repo.PreapprovedOfferRepository;
import me.anichakra.poc.creditcard.application.service.PreapprovedOfferService;
import me.anichakra.poc.pilot.framework.annotation.ApplicationService;

import javax.inject.Inject;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@ApplicationService
public class DefaultPreapprovedOfferService implements PreapprovedOfferService {

    @Inject
    private PreapprovedOfferRepository preapprovedOfferRepository;

    @Inject
    private CardApplicationRepository cardApplicationRepository;

    @Override
    public PreapprovedOffer create(PreapprovedOfferRequest request) {
        PreapprovedOffer offer = mapRequestToOffer(request);
        return preapprovedOfferRepository.saveAndFlush(offer);
    }

    @Override
    public List<PreapprovedOffer> createBatch(List<PreapprovedOfferRequest> requests) {
        return requests.stream().map(this::create).collect(Collectors.toList());
    }

    @Override
    public List<PreapprovedOffer> getAll() {
        return preapprovedOfferRepository.findAll();
    }

    @Override
    public PreapprovedOffer getById(UUID id) {
        return preapprovedOfferRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Offer not found: " + id));
    }

    @Override
    public CardApplication accept(UUID offerId) {
        PreapprovedOffer offer = preapprovedOfferRepository.findById(offerId)
                .orElseThrow(() -> new IllegalArgumentException("Offer not found: " + offerId));

        if (!"ACTIVE".equals(offer.getStatus())) {
            throw new IllegalStateException("Offer is not active: " + offerId);
        }
        if (offer.getExpiresAt() != null && offer.getExpiresAt().isBefore(LocalDateTime.now())) {
            offer.setStatus("EXPIRED");
            preapprovedOfferRepository.saveAndFlush(offer);
            throw new IllegalStateException("Offer has expired: " + offerId);
        }

        // Build pre-filled CardApplication — income/housing intentionally left blank for customer to fill in
        Applicant applicant = new Applicant();
        applicant.setFirstName(offer.getFirstName());
        applicant.setLastName(offer.getLastName());
        applicant.setSsn(offer.getSsn() != null ? offer.getSsn() : "000-00-0000");
        applicant.setDob(offer.getDob());
        applicant.setEmail(offer.getEmail());
        applicant.setPhone(offer.getPhone());
        applicant.setAddress(offer.getAddress());
        applicant.setExistingBankRelationship(offer.getExistingBankRelationship());
        applicant.setEmployerName(offer.getEmployerName());
        // annualIncome and monthlyHousingPayment deliberately not set — customer must provide these
        applicant.setAnnualIncome(java.math.BigDecimal.ONE); // temporary placeholder to satisfy @Positive constraint
        if (offer.getEmploymentType() != null) {
            try {
                applicant.setEmploymentType(EmploymentType.valueOf(offer.getEmploymentType()));
            } catch (IllegalArgumentException e) {
                applicant.setEmploymentType(EmploymentType.EMPLOYED);
            }
        } else {
            applicant.setEmploymentType(EmploymentType.EMPLOYED);
        }

        CardRequest cardRequest = new CardRequest();
        if (offer.getOfferedCardType() != null) {
            try {
                cardRequest.setCardType(CardType.valueOf(offer.getOfferedCardType()));
            } catch (IllegalArgumentException e) {
                cardRequest.setCardType(CardType.CASH_BACK);
            }
        } else {
            cardRequest.setCardType(CardType.CASH_BACK);
        }
        cardRequest.setRequestedCreditLimit(offer.getOfferedCreditLimit());

        CardApplication app = new CardApplication();
        app.setApplicant(applicant);
        app.setCardRequest(cardRequest);
        app.setStatus(ApplicationStatus.PRE_APPROVED);

        CardApplication saved = cardApplicationRepository.saveAndFlush(app);

        // Mark offer as accepted and link to the pre-approved application
        offer.setStatus("ACCEPTED");
        offer.setAcceptedAt(LocalDateTime.now());
        offer.setApplicationId(saved.getId());
        preapprovedOfferRepository.saveAndFlush(offer);

        return saved;
    }

    @Override
    public PreapprovedOffer cancel(UUID offerId) {
        PreapprovedOffer offer = preapprovedOfferRepository.findById(offerId)
                .orElseThrow(() -> new IllegalArgumentException("Offer not found: " + offerId));
        offer.setStatus("CANCELLED");
        return preapprovedOfferRepository.saveAndFlush(offer);
    }

    private PreapprovedOffer mapRequestToOffer(PreapprovedOfferRequest request) {
        PreapprovedOffer offer = new PreapprovedOffer();
        offer.setFirstName(request.getFirstName());
        offer.setLastName(request.getLastName());
        offer.setEmail(request.getEmail());
        offer.setPhone(request.getPhone());
        offer.setSsn(request.getSsn());
        offer.setDob(request.getDob());
        offer.setAddress(request.getAddress());
        offer.setEmployerName(request.getEmployerName());
        offer.setEmploymentType(request.getEmploymentType());
        offer.setAnnualIncome(request.getAnnualIncome());
        offer.setExistingBankRelationship(request.getExistingBankRelationship());
        offer.setOfferedCardType(request.getOfferedCardType());
        offer.setOfferedCreditLimit(request.getOfferedCreditLimit());
        offer.setOfferedApr(request.getOfferedApr());
        offer.setTargetSegment(request.getTargetSegment());
        offer.setTargetBranch(request.getTargetBranch());
        offer.setTargetLocation(request.getTargetLocation());
        offer.setStatus("ACTIVE");
        int expiryDays = request.getExpiryDays() != null ? request.getExpiryDays() : 30;
        offer.setExpiresAt(LocalDateTime.now().plusDays(expiryDays));
        return offer;
    }
}
