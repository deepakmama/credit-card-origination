package me.anichakra.poc.creditcard.credit;

import me.anichakra.poc.pilot.framework.annotation.Microservice;
import me.anichakra.poc.pilot.framework.web.MicroserviceApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Microservice
@ComponentScan(basePackages = {"me.anichakra.poc.pilot", "me.anichakra.poc.creditcard.credit"})
@EntityScan(basePackages = {"me.anichakra.poc.pilot", "me.anichakra.poc.creditcard.credit"})
@EnableJpaRepositories(basePackages = {"me.anichakra.poc.creditcard.credit"})
public class CreditDecisioningServiceApplication {

    public static void main(String[] args) {
        MicroserviceApplication.start(args);
    }
}
