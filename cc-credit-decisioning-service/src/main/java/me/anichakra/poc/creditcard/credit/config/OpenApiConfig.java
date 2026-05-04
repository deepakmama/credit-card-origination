package me.anichakra.poc.creditcard.credit.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Credit Decisioning Service")
                        .description("Drools-based credit decisioning engine supporting CASH_BACK, BALANCE_TRANSFER, and NEW_TO_CREDIT card products.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Citizens Bank Innovation Lab")
                                .email("creditcard-los@citizensbank.com"))
                        .license(new License()
                                .name("Citizens Bank Internal")
                                .url("https://citizensbank.com")));
    }
}
