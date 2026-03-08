package me.anichakra.poc.creditcard.balancetransfer.service.impl;

import me.anichakra.poc.creditcard.balancetransfer.service.BalanceTransferSimulatorService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class DefaultBalanceTransferSimulatorService implements BalanceTransferSimulatorService {

    @Override
    public String generateReferenceNumber(String sourceBank) {
        String prefix = sourceBank != null && sourceBank.length() >= 3
                ? sourceBank.substring(0, 3).toUpperCase()
                : "BNK";
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        int suffix = ThreadLocalRandom.current().nextInt(1000, 9999);
        return prefix + "-" + timestamp + "-" + suffix;
    }

    @Override
    public int getEstimatedCompletionDays() {
        return ThreadLocalRandom.current().nextInt(3, 6);
    }
}
