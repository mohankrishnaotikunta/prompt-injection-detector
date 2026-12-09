package com.mohan.promptguard.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI promptGuardOpenApi() {
        return new OpenAPI().info(new Info()
                .title("Prompt Injection Detector")
                .version("1.0.0")
                .description("Analyses prompts before they reach an LLM and flags prompt-injection and jailbreak attempts."));
    }
}
