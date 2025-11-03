package com.taxeasyfile.config; // Or wherever you put your config classes

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info().title("TaxEasyFile API")
                        .description("API documentation for the TaxEasyFile application.")
                        .version("1.0.0")
                        .contact(new Contact().name("Your Name").email("your.email@example.com"))
                        .license(new License().name("Apache 2.0").url("http://www.apache.org/licenses/LICENSE-2.0.html")))
                .servers(List.of(
                        new Server().url("http://localhost:8080").description("Development Server"),
                        new Server().url("https://your-production-url.com").description("Production Server")
                ))
                .externalDocs(new ExternalDocumentation()
                        .description("TaxEasyFile Wiki Documentation")
                        .url("https://taxeasyfile.atlassian.net/wiki")); // Example external docs
    }
}