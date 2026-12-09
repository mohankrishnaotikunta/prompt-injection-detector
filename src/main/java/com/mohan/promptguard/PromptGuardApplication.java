package com.mohan.promptguard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class PromptGuardApplication {

    public static void main(String[] args) {
        SpringApplication.run(PromptGuardApplication.class, args);
    }
}
