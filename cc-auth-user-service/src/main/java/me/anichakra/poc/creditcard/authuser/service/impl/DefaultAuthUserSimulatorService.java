package me.anichakra.poc.creditcard.authuser.service.impl;

import me.anichakra.poc.creditcard.authuser.service.AuthUserSimulatorService;
import org.springframework.stereotype.Service;

@Service
public class DefaultAuthUserSimulatorService implements AuthUserSimulatorService {

    @Override
    public boolean isEnrollmentSuccessful(String firstName, String lastName) {
        return firstName != null && !firstName.trim().isEmpty()
                && lastName != null && !lastName.trim().isEmpty();
    }
}
