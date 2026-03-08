package me.anichakra.poc.creditcard.balancetransfer.web;

import me.anichakra.poc.creditcard.balancetransfer.domain.BalanceTransferRecord;
import me.anichakra.poc.creditcard.balancetransfer.domain.CardApplicationInput;
import me.anichakra.poc.creditcard.balancetransfer.service.BalanceTransferCommandService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;

@RestController
@RequestMapping("/balance-transfer")
public class BalanceTransferCommandController {

    @Inject
    private BalanceTransferCommandService balanceTransferCommandService;

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public BalanceTransferRecord initiateTransfer(@RequestBody CardApplicationInput input) {
        return balanceTransferCommandService.initiateTransfer(input);
    }
}
