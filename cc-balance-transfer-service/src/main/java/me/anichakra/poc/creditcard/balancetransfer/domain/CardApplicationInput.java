package me.anichakra.poc.creditcard.balancetransfer.domain;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class CardApplicationInput {

    private UUID applicationId;
    private BigDecimal balanceTransferAmount;
    private String balanceTransferBank;
}
