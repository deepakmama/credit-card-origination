package me.anichakra.poc.creditcard.application;

import me.anichakra.poc.pilot.framework.annotation.Microservice;
import me.anichakra.poc.pilot.framework.rest.config.EnableRestConsumers;
import me.anichakra.poc.pilot.framework.web.MicroserviceApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Microservice
@EnableRestConsumers
@ComponentScan(basePackages = {"me.anichakra.poc.pilot", "me.anichakra.poc.creditcard.application"})
@EntityScan(basePackages = {"me.anichakra.poc.pilot", "me.anichakra.poc.creditcard.application"})
@EnableJpaRepositories(basePackages = {"me.anichakra.poc.creditcard.application"})
public class CardApplicationServiceApplication {

    public static void main(String[] args) {
        MicroserviceApplication.start(args);
    }
}
