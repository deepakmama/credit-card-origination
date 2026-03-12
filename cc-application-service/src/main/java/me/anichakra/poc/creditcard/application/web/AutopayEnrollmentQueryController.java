package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.AutopayEnrollment;
import me.anichakra.poc.creditcard.application.service.AutopayEnrollmentService;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
public class AutopayEnrollmentQueryController {

    @Inject
    private AutopayEnrollmentService autopayEnrollmentService;

    @GetMapping("/{id}/autopay")
    @ResponseBody
    public List<AutopayEnrollment> getAutopay(@PathVariable UUID id) {
        return autopayEnrollmentService.getByApplicationId(id);
    }
}
