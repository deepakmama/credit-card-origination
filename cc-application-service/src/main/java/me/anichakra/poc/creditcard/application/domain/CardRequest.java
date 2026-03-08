package me.anichakra.poc.creditcard.application.domain;

import lombok.Data;

import javax.persistence.Embeddable;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Embeddable
@Data
public class CardRequest {

    @NotNull
    @Enumerated(EnumType.STRING)
    private CardType cardType;

    private BigDecimal requestedCreditLimit;

    private BigDecimal balanceTransferAmount;

    private String balanceTransferBank;
}
