package com.mohan.promptguard.config;

import com.mohan.promptguard.detection.RiskScorer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DetectionConfig {

    @Bean
    public RiskScorer riskScorer(PromptGuardProperties properties) {
        return new RiskScorer(properties.threshold());
    }
}
