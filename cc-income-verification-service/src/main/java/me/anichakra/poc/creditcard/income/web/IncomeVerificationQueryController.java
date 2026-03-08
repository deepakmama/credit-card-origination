package me.anichakra.poc.creditcard.income.web;

import me.anichakra.poc.creditcard.income.domain.IncomeVerificationResult;
import me.anichakra.poc.creditcard.income.service.IncomeVerificationQueryService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.UUID;

@RestController
@RequestMapping("/income-verification")
public class IncomeVerificationQueryController {

    @Inject
    private IncomeVerificationQueryService incomeVerificationQueryService;

    @GetMapping("/{id}")
    @ResponseBody
    public IncomeVerificationResult getById(@PathVariable UUID id) {
        return incomeVerificationQueryService.getById(id);
    }

    @GetMapping("/application/{applicationId}")
    @ResponseBody
    public IncomeVerificationResult getByApplicationId(@PathVariable UUID applicationId) {
        return incomeVerificationQueryService.getByApplicationId(applicationId);
    }
}
