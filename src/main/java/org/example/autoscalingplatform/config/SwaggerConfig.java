package org.example.autoscalingplatform.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Cloud-Agnostic Auto-Scaling Platform API")
                        .version("1.0.0")
                        .description("Real-time auto-scaling strategy evaluation and comparison platform with multiple scaling algorithms")
                        .contact(new Contact()
                                .name("Marsian")
                                .email("marsian@example.com")
                                .url("https://github.com/marsian"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")));
    }
}