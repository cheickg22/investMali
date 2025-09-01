package com.investmali.investMali.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "InvestMali API",
                version = "v1",
                description = "Documentation des endpoints REST de InvestMali",
                contact = @Contact(name = "Abdaty Technologie", email = "mdz.dev54@gmail.com"),
                license = @License(name = "Licence Abdaty Technologie")
        )
)
public class OpenApiConfig {

}
