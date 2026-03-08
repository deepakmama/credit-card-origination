package me.anichakra.poc.creditcard.balancetransfer.service;

import me.anichakra.poc.creditcard.balancetransfer.domain.BalanceTransferRecord;
import me.anichakra.poc.creditcard.balancetransfer.domain.CardApplicationInput;

public interface BalanceTransferCommandService {
    BalanceTransferRecord initiateTransfer(CardApplicationInput input);
}
