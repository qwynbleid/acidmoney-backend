package org.acidsoft.acidmoneybackend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("AcidMoney Backend API")
                        .version("1.0")
                        .description(
                                "APIs for the AcidMoney application ecosystem. Includes client-side mobile activity event logging endpoints (to calculate DAU/MAU) and secured administrative endpoints for dashboard metrics and login audit trails.")
                        .contact(new Contact()
                                .name("Acidsoft Development Team")));
    }
}
