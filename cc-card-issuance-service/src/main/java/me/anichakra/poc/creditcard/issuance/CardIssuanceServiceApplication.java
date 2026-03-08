package me.anichakra.poc.creditcard.issuance;

import me.anichakra.poc.pilot.framework.annotation.Microservice;
import me.anichakra.poc.pilot.framework.web.MicroserviceApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Microservice
@ComponentScan(basePackages = {"me.anichakra.poc.pilot", "me.anichakra.poc.creditcard.issuance"})
@EntityScan(basePackages = {"me.anichakra.poc.pilot", "me.anichakra.poc.creditcard.issuance"})
@EnableJpaRepositories(basePackages = {"me.anichakra.poc.creditcard.issuance"})
public class CardIssuanceServiceApplication {

    public static void main(String[] args) {
        MicroserviceApplication.start(args);
    }
}
