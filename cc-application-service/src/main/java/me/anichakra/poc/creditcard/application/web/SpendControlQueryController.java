package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.SpendControl;
import me.anichakra.poc.creditcard.application.service.SpendControlService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
public class SpendControlQueryController {

    @Inject
    private SpendControlService spendControlService;

    @GetMapping("/{id}/spend-controls")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public List<SpendControl> getSpendControls(@PathVariable UUID id) {
        return spendControlService.getByApplicationId(id);
    }
}
