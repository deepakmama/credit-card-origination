package me.anichakra.poc.creditcard.income.web;

import me.anichakra.poc.creditcard.income.domain.CardApplicationInput;
import me.anichakra.poc.creditcard.income.domain.IncomeVerificationResult;
import me.anichakra.poc.creditcard.income.service.IncomeVerificationCommandService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;

@RestController
@RequestMapping("/income-verification")
public class IncomeVerificationCommandController {

    @Inject
    private IncomeVerificationCommandService incomeVerificationCommandService;

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public IncomeVerificationResult verify(@RequestBody CardApplicationInput input) {
        return incomeVerificationCommandService.verify(input);
    }
}
