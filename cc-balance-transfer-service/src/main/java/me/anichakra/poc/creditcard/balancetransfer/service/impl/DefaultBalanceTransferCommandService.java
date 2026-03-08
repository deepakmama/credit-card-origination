package me.anichakra.poc.creditcard.balancetransfer.service.impl;

import me.anichakra.poc.creditcard.balancetransfer.domain.BalanceTransferRecord;
import me.anichakra.poc.creditcard.balancetransfer.domain.CardApplicationInput;
import me.anichakra.poc.creditcard.balancetransfer.repo.BalanceTransferRecordRepository;
import me.anichakra.poc.creditcard.balancetransfer.service.BalanceTransferCommandService;
import me.anichakra.poc.creditcard.balancetransfer.service.BalanceTransferSimulatorService;
import me.anichakra.poc.pilot.framework.annotation.CommandService;

import javax.inject.Inject;

@CommandService
public class DefaultBalanceTransferCommandService implements BalanceTransferCommandService {

    @Inject
    private BalanceTransferSimulatorService balanceTransferSimulatorService;

    @Inject
    private BalanceTransferRecordRepository balanceTransferRecordRepository;

    @Override
    public BalanceTransferRecord initiateTransfer(CardApplicationInput input) {
        BalanceTransferRecord record = new BalanceTransferRecord();
        record.setApplicationId(input.getApplicationId());
        record.setTransferAmount(input.getBalanceTransferAmount());
        record.setSourceBank(input.getBalanceTransferBank());
        record.setReferenceNumber(
                balanceTransferSimulatorService.generateReferenceNumber(input.getBalanceTransferBank()));
        record.setStatus("INITIATED");
        record.setEstimatedCompletionDays(balanceTransferSimulatorService.getEstimatedCompletionDays());

        return balanceTransferRecordRepository.saveAndFlush(record);
    }
}
