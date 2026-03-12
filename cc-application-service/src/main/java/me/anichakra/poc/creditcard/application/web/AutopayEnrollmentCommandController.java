package me.anichakra.poc.creditcard.application.web;

import me.anichakra.poc.creditcard.application.domain.AutopayEnrollment;
import me.anichakra.poc.creditcard.application.domain.AutopayEnrollmentRequest;
import me.anichakra.poc.creditcard.application.service.AutopayEnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.UUID;

@RestController
@RequestMapping("/card-application")
public class AutopayEnrollmentCommandController {

    @Inject
    private AutopayEnrollmentService autopayEnrollmentService;

    @PostMapping("/{id}/autopay")
    @ResponseStatus(HttpStatus.CREATED)
    @ResponseBody
    public AutopayEnrollment enroll(@PathVariable UUID id, @RequestBody AutopayEnrollmentRequest request) {
        return autopayEnrollmentService.enroll(id, request);
    }

    @PostMapping("/{id}/autopay/cancel")
    @ResponseBody
    public AutopayEnrollment cancel(@PathVariable UUID id) {
        return autopayEnrollmentService.cancel(id);
    }
}
