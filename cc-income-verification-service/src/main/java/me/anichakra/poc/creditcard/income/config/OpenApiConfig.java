package me.anichakra.poc.creditcard.income.config;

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
                        .title("Income Verification Service")
                        .description("Argyle-based income and employment verification for credit card applicants.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Citizens Bank Innovation Lab")
                                .email("creditcard-los@citizensbank.com"))
                        .license(new License()
                                .name("Citizens Bank Internal")
                                .url("https://citizensbank.com")));
    }
}
