package me.anichakra.poc.creditcard.prove.config;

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
                        .title("PROVE Identity Prefill Service")
                        .description("Phone-based identity verification and applicant data prefill using PROVE.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Citizens Bank Innovation Lab")
                                .email("creditcard-los@citizensbank.com"))
                        .license(new License()
                                .name("Citizens Bank Internal")
                                .url("https://citizensbank.com")));
    }
}
